package io.github.liroxlabs.shopee.api.discount.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.discount.end_discount}
 * ({@code POST /api/v2/discount/end_discount}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EndDiscountRequest {

    private Long discountId;

    private EndDiscountRequest(Long discountId) {
        this.discountId = discountId;
        validate();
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
}