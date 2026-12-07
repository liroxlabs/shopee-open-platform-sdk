package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import io.github.liroxlabs.shopee.api.product.enums.ItemStatus;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.get_kit_item_info}.
 *
 * <p>Fields follow the doc response sample, which carries more detail than
 * the parameter tree (e.g. {@code image} instead of {@code images},
 * {@code video_list} as an array, {@code category_id} as a scalar).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetKitItemInfoResult {

    private KitProductInfo productInfo;

    /** Info of the kit item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class KitProductInfo {

        private Long itemId;

        private String itemName;

        /** Scalar in the sample (the parameter tree says int64[]). */
        private Long categoryId;

        private ItemStatus itemStatus;

        private String itemSku;

        private Long createTime;

        private Long updateTime;

        private KitImageGroup image;

        private List<KitAttributeEntry> attributes;

        private String weight;

        private KitDimensionEntry dimension;

        private KitBrandInfo brandInfo;

        private List<KitModelInfoEntry> modelList;

        private KitPreOrderInfo preOrderInfo;

        private List<KitTierVariationEntry> tierVariationList;

        private List<KitLogisticInfoResult> logisticInfo;

        private KitSyncSettingResult syncSetting;

        private List<KitVideoEntry> videoList;

        private KitDescriptionInfo descriptionInfo;

        private String descriptionType;
    }

    /** Image group. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class KitImageGroup {
        private List<String> imageIdList;
        private List<String> imageUrlList;
        /** 1:1 or 3:4. */
        private String imageRatio;
    }

    /** One attribute of the kit item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class KitAttributeEntry {

        private Long attributeId;

        private String originalAttributeName;

        private List<KitAttributeValueEntry> attributeValueList;
    }

    /** One attribute value. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class KitAttributeValueEntry {
        private Long valueId;
        private String originalValueName;
        private String valueUnit;
    }

    /** Package dimension in CM. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class KitDimensionEntry {
        private Integer packageLength;
        private Integer packageWidth;
        private Integer packageHeight;
    }

    /** Brand of the kit item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class KitBrandInfo {
        private Long brandId;
        private String originalBrandName;
    }

    /** One kit model. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class KitModelInfoEntry {

        private Long modelId;

        /** String in the sample (the parameter tree says int64). */
        private String modelSku;

        private Double originalPrice;

        private List<Integer> tierIndex;

        private List<KitComponentInfoEntry> componentList;
    }

    /** One component of a kit model. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class KitComponentInfoEntry {

        private Long componentItemId;

        private String componentItemName;

        private Long componentModelId;

        private String componentModelName;

        private Integer quantity;

        private Boolean mainComponent;

        private String componentItemOrModelImage;

        private String componentItemOrModelSku;
    }

    /** Pre-order info. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class KitPreOrderInfo {
        private Boolean isPreOrder;
        private Integer daysToShip;
    }

    /** One tier variation. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class KitTierVariationEntry {

        private String name;

        private List<KitTierVariationOptionEntry> optionList;

        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class KitTierVariationOptionEntry {

            private String option;

            /** The sample omits image; the parameter tree says object[]. */
            private List<KitTierVariationOptionImage> image;
        }

        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class KitTierVariationOptionImage {
            private String imageId;
            private String imageUrl;
        }
    }

    /** One logistic channel. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class KitLogisticInfoResult {
        private Boolean enabled;
        private Boolean isFree;
        private Long logisticId;
        private String logisticName;
        private Long sizeId;
    }

    /** Sync setting. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class KitSyncSettingResult {
        private Boolean autoSyncDts;
    }

    /** One video. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class KitVideoEntry {
        private String videoUrl;
        private String thumbnailUrl;
        private Integer duration;
    }

    /** Rich text description. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class KitDescriptionInfo {
        private ExtendedDescriptionResult extendedDescription;
    }

    /** Extended description. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ExtendedDescriptionResult {
        private List<DescriptionFieldResult> fieldList;
    }

    /** One extended description field. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DescriptionFieldResult {

        private String fieldType;

        private String text;

        private DescriptionImageResult imageInfo;
    }

    /** Image of an extended description field. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DescriptionImageResult {
        private String imageId;
        private String imageUrl;
    }
}