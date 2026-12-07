package io.github.liroxlabs.shopee.api.shopflashsale.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop_flash_sale.get_time_slot_id}
 * ({@code GET /api/v2/shop_flash_sale/get_time_slot_id}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetTimeSlotIdRequest {

    /** Start time; min = now, max = 2145887999. */
    private Long startTime;

    /** End time; should be greater than start_time. */
    private Long endTime;

    private GetTimeSlotIdRequest(Builder b) {
        this.startTime = b.startTime;
        this.endTime = b.endTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("start_time", String.valueOf(startTime));
        m.put("end_time", String.valueOf(endTime));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (startTime == null || startTime <= 0L) {
            throw new IllegalArgumentException("startTime is required");
        }
        if (endTime == null || endTime <= 0L) {
            throw new IllegalArgumentException("endTime is required");
        }
        if (endTime <= startTime) {
            throw new IllegalArgumentException("endTime must be greater than startTime");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long startTime;
        private Long endTime;

        public Builder startTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }

        public Builder endTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }

        public GetTimeSlotIdRequest build() {
            GetTimeSlotIdRequest request = new GetTimeSlotIdRequest(this);
            request.validate();
            return request;
        }
    }
}