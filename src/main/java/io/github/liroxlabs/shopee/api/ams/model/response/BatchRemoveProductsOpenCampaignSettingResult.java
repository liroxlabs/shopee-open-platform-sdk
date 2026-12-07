package io.github.liroxlabs.shopee.api.ams.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.ams.model.common.FailedCampaignEntry;

/**
 * Response of
 * {@code v2.ams.batch_remove_products_open_campaign_setting}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BatchRemoveProductsOpenCampaignSettingResult {

    /** The campaigns that failed to be removed. */
    private List<FailedCampaignEntry> failedList;

    /** The campaign ids that were removed successfully. */
    private List<Long> successList;

    /** One failed campaign with the error details. */
}
