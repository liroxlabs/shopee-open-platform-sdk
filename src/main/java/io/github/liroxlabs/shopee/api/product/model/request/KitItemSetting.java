package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * The {@code item_setting} object of add_kit_item / update_kit_item.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KitItemSetting {

    /** Required: name of the kit item. */
    private String itemName;

    /** Required: item images with 1:1 ratio. */
    private KitImageEntry images;

    /** Optional: item images with 3:4 ratio. */
    private KitImageEntry longImages;

    /** Optional: video upload ids (at most one). */
    private List<String> videoUploadId;

    /** Required when description_type is normal. */
    private String description;

    /** Required when description_type is extended. */
    private WeightDescriptionInfo descriptionInfo;

    /** Required: {@code normal} or {@code extended}. */
    private String descriptionType;

    /** Optional: logistic channel settings. */
    private List<LogisticInfoEntry> logisticInfo;

    /** Whether the kit item is unlisted. */
    private Boolean unlisted;

    /** Optional: SKU tag of the item. */
    private String itemSku;

    /** Optional: weight of the kit item in KG. */
    private Double weight;

    /** Optional: dimension of the kit item (CM). */
    private ModelDimensionEntry dimension;

    /** Pre-order setting. */
    private ModelPreOrderEntry preOrder;

    /** Required: model list (at most 9). */
    private List<KitModelEntry> modelList;

    /**
     * Optional: tier variation list - only one tier variation is supported,
     * 1-9 kit variations.
     */
    private List<TierVariationEntry> tierVariationList;

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate(boolean forUpdate) {
        if (itemName == null || itemName.isEmpty()) {
            throw new IllegalArgumentException("itemName is required");
        }
        if (images == null || images.getImageIdList() == null || images.getImageIdList().isEmpty()) {
            throw new IllegalArgumentException("images.imageIdList must not be empty");
        }
        if (!"normal".equals(descriptionType) && !"extended".equals(descriptionType)) {
            throw new IllegalArgumentException("descriptionType must be normal or extended");
        }
        if ("normal".equals(descriptionType) && (description == null || description.isEmpty())) {
            throw new IllegalArgumentException("description is required when descriptionType is normal");
        }
        if ("extended".equals(descriptionType) && descriptionInfo == null) {
            throw new IllegalArgumentException("descriptionInfo is required when descriptionType is extended");
        }
        if (modelList == null || modelList.isEmpty() || modelList.size() > 9) {
            throw new IllegalArgumentException("modelList length must be between 1 and 9");
        }
        for (KitModelEntry model : modelList) {
            if (model == null) {
                throw new IllegalArgumentException("modelList must not contain null entries");
            }
            if (forUpdate) {
                model.validateForUpdate();
            } else {
                model.validate();
            }
        }
        if (tierVariationList != null && tierVariationList.size() > 1) {
            throw new IllegalArgumentException("only one tier variation is supported");
        }
        if (videoUploadId != null && videoUploadId.size() > 1) {
            throw new IllegalArgumentException("only one videoUploadId is accepted");
        }
    }

    /** One logistic channel setting of a kit item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class LogisticInfoEntry {

        /** Required: id of the channel. */
        private Long logisticId;

        /** Required: whether the channel is enabled for this kit item. */
        private Boolean enabled;

        /** Shipping fee (only needed when fee_type = CUSTOM_PRICE). */
        private Double shippingFee;

        /** Size id (only needed when fee_type = SIZE_SELECTION). */
        private Long sizeId;

        /** Whether to cover the shipping fee for the buyer. */
        private Boolean isFree;
    }
}