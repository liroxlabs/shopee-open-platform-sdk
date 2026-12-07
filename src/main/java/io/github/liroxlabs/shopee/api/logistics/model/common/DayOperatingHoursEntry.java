package io.github.liroxlabs.shopee.api.logistics.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/*
 * Shared entity of the logistics module.

 * <p>Extracted from identical nested definitions: UpdateOperatingHoursRequest, GetOperatingHoursResult.
 * The original nested classes were removed so that request and response
 * models share this single type.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DayOperatingHoursEntry {

    /** Start time. */
    private String startTime;

    /** End time. */
    private String endTime;

    public DayOperatingHoursEntry() {
    }

    public DayOperatingHoursEntry(String startTime, String endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }
}
