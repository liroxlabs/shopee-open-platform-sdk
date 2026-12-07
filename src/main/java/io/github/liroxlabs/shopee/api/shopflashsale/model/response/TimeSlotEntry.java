package io.github.liroxlabs.shopee.api.shopflashsale.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One flash sale timeslot (entry of the array response of
 * {@code v2.shop_flash_sale.get_time_slot_id}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class TimeSlotEntry {

    /** Id of the timeslot. */
    private Long timeslotId;

    /** The start time of the time slot. */
    private Long startTime;

    /** The end time of the time slot. */
    private Long endTime;
}