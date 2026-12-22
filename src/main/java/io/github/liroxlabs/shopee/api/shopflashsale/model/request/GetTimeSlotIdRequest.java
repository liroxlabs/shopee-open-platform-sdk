package io.github.liroxlabs.shopee.api.shopflashsale.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.shop_flash_sale.get_time_slot_id}
 * ({@code GET /api/v2/shop_flash_sale/get_time_slot_id}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetTimeSlotIdRequest {

    /** Start time; min = now, max = 2145887999. */
    private Long startTime;

    /** End time; should be greater than start_time. */
    private Long endTime;

    private GetTimeSlotIdRequest(Long startTime, Long endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
        validate();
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
}