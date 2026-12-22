package io.github.liroxlabs.shopee.api.logistics.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/*
 * Shared entity of the logistics module.

 * <p>Extracted from identical nested definitions: UpdateOperatingHoursRequest, GetOperatingHoursResult.
 * The original nested classes were removed so that request and response
 * models share this single type.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class WeeklyOperatingHoursEntry {

    /** Monday opening hours. */
    private DayOperatingHoursEntry monday;

    /** Tuesday opening hours. */
    private DayOperatingHoursEntry tuesday;

    /** Wednesday opening hours. */
    private DayOperatingHoursEntry wednesday;

    /** Thursday opening hours. */
    private DayOperatingHoursEntry thursday;

    /** Friday opening hours. */
    private DayOperatingHoursEntry friday;

    /** Saturday opening hours. */
    private DayOperatingHoursEntry saturday;

    /** Sunday opening hours. */
    private DayOperatingHoursEntry sunday;

    /** Public holiday opening hours. */
    private DayOperatingHoursEntry publicHoliday;

}
