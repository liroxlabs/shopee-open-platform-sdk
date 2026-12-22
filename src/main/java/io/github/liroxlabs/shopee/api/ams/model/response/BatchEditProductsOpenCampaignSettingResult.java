package io.github.liroxlabs.shopee.api.ams.model.response;

import io.github.liroxlabs.shopee.api.ams.model.common.FailedCampaignEntry;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of
 * {@code v2.ams.batch_edit_products_open_campaign_setting}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BatchEditProductsOpenCampaignSettingResult {

    /** The campaigns that failed to be updated. */
    private List<FailedCampaignEntry> failedList;

    /** The campaign ids that were updated successfully. */
    private List<Long> successList;

    /** One failed campaign with the error details. */
}
