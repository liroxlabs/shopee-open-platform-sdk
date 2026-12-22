package io.github.liroxlabs.shopee.api.logistics.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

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
public class SpecialOperatingHoursEntry {

    /** Name of the special period. */
    private String name;

    /** Start date of the special period. */
    private String startDate;

    /** End date of the special period. */
    private String endDate;

    /** Per-day opening hours of the special period. */
    private List<SpecialDayHoursEntry> operatingHours;

}
