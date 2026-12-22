package io.github.liroxlabs.shopee.api.ams.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/*
 * Shared entity of the ams module.

 * <p>Extracted from identical nested definitions: BatchAddProductsToOpenCampaignResult, CreateNewTargetedCampaignResult, EditProductListOfTargetedCampaignResult.
 * The original nested classes were removed so that request and response
 * models share this single type.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class FailedItemEntry {

    /** Item ID. */
    private Long itemId;

    /** Failure error code. */
    private String failError;

    /** Failure message. */
    private String failMessage;

}
