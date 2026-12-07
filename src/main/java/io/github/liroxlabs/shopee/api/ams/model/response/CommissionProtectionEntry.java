package io.github.liroxlabs.shopee.api.ams.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One commission protection period, shared by the open campaign item list
 * ({@code v2.ams.get_open_campaign_added_product}) and the targeted campaign
 * settings ({@code v2.ams.get_targeted_campaign_settings}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CommissionProtectionEntry {

    /** Commission rate; 1.1 means 1.1%, two decimal places supported. */
    private Float commissionRate;

    /** Protection period end time, in seconds. */
    private Long protectionPeriodEndTime;
}