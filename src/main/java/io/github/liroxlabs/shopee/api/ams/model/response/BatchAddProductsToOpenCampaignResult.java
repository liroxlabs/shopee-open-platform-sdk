package io.github.liroxlabs.shopee.api.ams.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.ams.model.common.FailedItemEntry;

/**
 * Response of {@code v2.ams.batch_add_products_to_open_campaign}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BatchAddProductsToOpenCampaignResult {

    /** The items that failed to be added to the open campaign. */
    private List<FailedItemEntry> failedList;

    /** The item ids that were added successfully. */
    private List<Long> successList;

    /** One failed item with the error details. */
}
