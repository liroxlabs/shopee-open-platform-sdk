package io.github.liroxlabs.shopee.api.order.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.order.get_buyer_invoice_info}
 * ({@code POST /api/v2/order/get_buyer_invoice_info}).
 * VN, TH and PH local sellers only: buyer submitted invoice info.
 *
 * <p>Note: this endpoint returns its payload at the <b>top level</b> of the
 * envelope (field {@code invoice_info_list}), not inside {@code response} -
 * the facade applies the corresponding {@code dataField} automatically.
 *
 * <p>Shopee limitation enforced by {@link #validate()} (called from
 * {@link Builder#build()}): {@code queries} required, non-empty.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetBuyerInvoiceInfoRequest {

    private final List<BuyerInvoiceQuery> queries;

    private GetBuyerInvoiceInfoRequest(Builder b) {
        this.queries = b.queries;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** The request as its JSON payload. */
    public Object toPayload() {
        return this;
    }

    /** Validates the required fields. */
    public void validate() {
        if (queries == null || queries.isEmpty()) {
            throw new IllegalArgumentException("queries is required (non-empty)");
        }
        for (BuyerInvoiceQuery query : queries) {
            if (query == null) {
                throw new IllegalArgumentException("queries must not contain null entries");
            }
            query.validate();
        }
    }

    public static final class Builder {

        private List<BuyerInvoiceQuery> queries;

        /** Required: the orders to look up. */
        public Builder queries(List<BuyerInvoiceQuery> queries) {
            this.queries = queries;
            return this;
        }

        public GetBuyerInvoiceInfoRequest build() {
            GetBuyerInvoiceInfoRequest request = new GetBuyerInvoiceInfoRequest(this);
            request.validate();
            return request;
        }
    }
}