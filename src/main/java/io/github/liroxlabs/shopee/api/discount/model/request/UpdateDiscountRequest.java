package io.github.liroxlabs.shopee.api.discount.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.discount.update_discount}
 * ({@code POST /api/v2/discount/update_discount}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateDiscountRequest {

    private Long discountId;

    /** Title of the discount. */
    private String discountName;

    /** The new start time must be later than the original start time. */
    private Long startTime;

    private Long endTime;

    private UpdateDiscountRequest(Long discountId, String discountName, Long startTime, Long endTime) {
        this.discountId = discountId;
        this.discountName = discountName;
        this.startTime = startTime;
        this.endTime = endTime;
        validate();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("discount_id", discountId);
        m.put("discount_name", discountName);
        m.put("start_time", startTime);
        m.put("end_time", endTime);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (discountId == null || discountId <= 0L) {
            throw new IllegalArgumentException("discountId is required");
        }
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