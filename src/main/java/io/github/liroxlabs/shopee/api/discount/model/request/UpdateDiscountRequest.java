package io.github.liroxlabs.shopee.api.discount.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.discount.update_discount}
 * ({@code POST /api/v2/discount/update_discount}).
 */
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

    private UpdateDiscountRequest(Builder b) {
        this.discountId = b.discountId;
        this.discountName = b.discountName;
        this.startTime = b.startTime;
        this.endTime = b.endTime;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long discountId;
        private String discountName;
        private Long startTime;
        private Long endTime;

        public Builder discountId(Long discountId) {
            this.discountId = discountId;
            return this;
        }

        public Builder discountName(String discountName) {
            this.discountName = discountName;
            return this;
        }

        public Builder startTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }

        public Builder endTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }

        public UpdateDiscountRequest build() {
            UpdateDiscountRequest request = new UpdateDiscountRequest(this);
            request.validate();
            return request;
        }
    }
}