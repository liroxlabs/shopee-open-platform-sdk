package io.github.liroxlabs.shopee.api.payment.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.payment.get_escrow_detail_batch}
 * ({@code POST /api/v2/payment/get_escrow_detail_batch}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetEscrowDetailBatchRequest {

    /** Max number of orders per request. */
    public static final int MAX_ORDER_COUNT = 50;

    /**
     * Shopee's unique identifiers for the orders (limit 1-50; 1-20 is
     * recommended).
     */
    private List<String> orderSnList;

    private GetEscrowDetailBatchRequest(Builder b) {
        this.orderSnList = b.orderSnList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (orderSnList == null || orderSnList.isEmpty()) {
            throw new IllegalArgumentException("orderSnList is required");
        }
        if (orderSnList.size() > MAX_ORDER_COUNT) {
            throw new IllegalArgumentException(
                    "orderSnList supports at most " + MAX_ORDER_COUNT + " entries");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private List<String> orderSnList;

        public Builder orderSnList(List<String> orderSnList) {
            this.orderSnList = orderSnList;
            return this;
        }

        public GetEscrowDetailBatchRequest build() {
            GetEscrowDetailBatchRequest request = new GetEscrowDetailBatchRequest(this);
            request.validate();
            return request;
        }
    }
}