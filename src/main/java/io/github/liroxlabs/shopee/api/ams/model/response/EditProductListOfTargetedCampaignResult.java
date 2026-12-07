package io.github.liroxlabs.shopee.api.ams.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.ams.model.common.FailedItemEntry;

/**
 * Response of
 * {@code v2.ams.edit_product_list_of_targeted_campaign}. Successful items
 * are not returned; only the failed ones.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EditProductListOfTargetedCampaignResult {

    /** The items that failed to be edited. */
    private List<FailedItemEntry> failItemList;

    /** One failed item with the error details. */
}
