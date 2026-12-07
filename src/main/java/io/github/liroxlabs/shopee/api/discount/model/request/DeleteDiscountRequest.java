package io.github.liroxlabs.shopee.api.discount.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.discount.delete_discount}
 * ({@code POST /api/v2/discount/delete_discount}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteDiscountRequest {

    private Long discountId;

    private DeleteDiscountRequest(Builder b) {
        this.discountId = b.discountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("discount_id", discountId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (discountId == null || discountId <= 0L) {
            throw new IllegalArgumentException("discountId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long discountId;

        public Builder discountId(Long discountId) {
            this.discountId = discountId;
            return this;
        }

        public DeleteDiscountRequest build() {
            DeleteDiscountRequest request = new DeleteDiscountRequest(this);
            request.validate();
            return request;
        }
    }
}