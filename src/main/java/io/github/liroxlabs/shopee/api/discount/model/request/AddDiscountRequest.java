package io.github.liroxlabs.shopee.api.discount.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.discount.add_discount}
 * ({@code POST /api/v2/discount/add_discount}).
 *
 * <p>The start time must be at least 1 hour later than the current time and
 * the discount period must be less than 180 days.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddDiscountRequest {

    /** Title of the discount. */
    private String discountName;

    private Long startTime;

    private Long endTime;

    private AddDiscountRequest(String discountName, Long startTime, Long endTime) {
        this.discountName = discountName;
        this.startTime = startTime;
        this.endTime = endTime;
        validate();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("discount_name", discountName);
        m.put("start_time", startTime);
        m.put("end_time", endTime);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (discountName == null || discountName.trim().isEmpty()) {
            throw new IllegalArgumentException("discountName is required");
        }
        if (startTime == null || startTime <= 0L) {
            throw new IllegalArgumentException("startTime is required");
        }
        if (endTime == null || endTime <= 0L) {
            throw new IllegalArgumentException("endTime is required");
        }
        if (endTime <= startTime) {
            throw new IllegalArgumentException("endTime must be later than startTime");
        }
    }
}