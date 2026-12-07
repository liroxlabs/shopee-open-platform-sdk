package io.github.liroxlabs.shopee.api.payment.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.payment.get_escrow_detail}
 * ({@code GET /api/v2/payment/get_escrow_detail}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetEscrowDetailRequest {

    /** Shopee's unique identifier for an order. */
    private String orderSn;

    private GetEscrowDetailRequest(Builder b) {
        this.orderSn = b.orderSn;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("order_sn", orderSn);
        return m;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (orderSn == null || orderSn.isEmpty()) {
            throw new IllegalArgumentException("orderSn is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String orderSn;

        public Builder orderSn(String orderSn) {
            this.orderSn = orderSn;
            return this;
        }

        public GetEscrowDetailRequest build() {
            GetEscrowDetailRequest request = new GetEscrowDetailRequest(this);
            request.validate();
            return request;
        }
    }
}