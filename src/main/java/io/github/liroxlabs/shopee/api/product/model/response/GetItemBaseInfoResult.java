package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import io.github.liroxlabs.shopee.api.product.enums.ItemStatus;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.product.model.common.AdvanceStockEntry;
import io.github.liroxlabs.shopee.api.product.model.common.AttributeValueEntry;
import io.github.liroxlabs.shopee.api.product.model.common.DimensionEntry;
import io.github.liroxlabs.shopee.api.product.model.common.PreOrderInfo;
import io.github.liroxlabs.shopee.api.product.model.common.StockSummaryInfo;
import io.github.liroxlabs.shopee.api.product.model.common.VehicleInfoEntry;

/**
 * Payload of {@code v2.product.get_item_base_info}.
 *
 * <p>Note: the doc parameter tree lists {@code complaint_policy},
 * {@code tax_info}, {@code description_info}, {@code description_type} and
 * {@code stock_info_v2} at the response top level, but the official response
 * sample nests them inside each item entry - the sample wins (samples-win
 * rule), so they are modelled as fields of {@link ItemBaseEntry}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemBaseInfoResult {

    private List<ItemBaseEntry> itemList;

    /** Base info of one item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemBaseEntry {

        private Long itemId;

        private Long categoryId;

        private String itemName;

        /** Only when description_type is normal. */
        private String description;

        private String itemSku;

        private Long createTime;

        private Long updateTime;

        private List<AttributeEntry> attributeList;

        /** Absent when the item has models. */
        private List<PriceInfoEntry> priceInfo;

        private ImageInfo image;

        /** Weight of the item in KG. */
        private String weight;

        private DimensionEntry dimension;

        private List<LogisticInfoEntry> logisticInfo;

        private PreOrderInfo preOrder;

        private List<WholesaleEntry> wholesales;

        /** E.g. NEW, USED, NEW/USED. */
        private String condition;

        /** Url of the size chart image. */
        private String sizeChart;

        private ItemStatus itemStatus;

        private Boolean deboost;

        private Boolean hasModel;

        private Long defaultModelId;

        private Long promotionId;

        private Boolean hasPromotion;

        private List<VideoInfoEntry> videoInfo;

        private BrandEntry brand;

        private Integer itemDangerous;

        private String gtinCode;

        private Long sizeChartId;

        private Long medicineId;

        private PromotionImageInfo promotionImage;

        private CompatibilityInfo compatibilityInfo;

        private Long scheduledPublishTime;

        private Long authorisedBrandId;

        private Long sspId;

        private Boolean isFulfillmentByShopee;

        private TagInfo tag;

        private PurchaseLimitInfo purchaseLimitInfo;

        private CertificationInfo certificationInfo;

        /** Returned inside the item entry (sample) for PL local sellers. */
        private ComplaintPolicy complaintPolicy;

        /** Returned inside the item entry (sample) when need_tax_info is true. */
        private TaxInfo taxInfo;

        /** Returned inside the item entry (sample) for extended descriptions. */
        private DescriptionInfo descriptionInfo;

        private String descriptionType;

        /** Returned inside the item entry (sample). */
        private StockInfoV2 stockInfoV2;
    }

    /** One attribute of the item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AttributeEntry {

        private Long attributeId;

        private String originalAttributeName;

        private Boolean isMandatory;

        private List<AttributeValueEntry> attributeValueList;
    }

    /** One value of an item attribute. */

    /** Price info (multi currency). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PriceInfoEntry {

        private String currency;

        private Double originalPrice;

        private Double currentPrice;

        private Double inflatedPriceOfOriginalPrice;

        private Double inflatedPriceOfCurrentPrice;

        private Double sipItemPrice;

        private String sipItemPriceSource;

        private Double localPrice;

        private Double localPromotionPrice;
    }

    /** Image list. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ImageInfo {
        private List<String> imageUrlList;
        private List<String> imageIdList;
        private String imageRatio;
    }

    /** Package dimension in CM. */

    /** One logistic channel. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class LogisticInfoEntry {

        private Long logisticId;

        private String logisticName;

        private Boolean enabled;

        private Double shippingFee;

        private Long sizeId;

        private Boolean isFree;

        private Double estimatedShippingFee;
    }

    /** Pre-order info. */

    /** One wholesale tier. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class WholesaleEntry {
        private Integer minCount;
        private Integer maxCount;
        private Double unitPrice;
        private Double inflatedPriceOfUnitPrice;
    }

    /** One video. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class VideoInfoEntry {
        private String videoUrl;
        private String thumbnailUrl;
        private Integer duration;
    }

    /** Brand. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BrandEntry {
        private Long brandId;
        private String originalBrandName;
    }

    /** Promotion image list. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PromotionImageInfo {
        private List<String> imageIdList;
        private List<String> imageUrlList;
        private String imageRatio;
    }

    /** Vehicle compatibility. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CompatibilityInfo {
        private List<VehicleInfoEntry> vehicleInfoList;
    }

    /** One compatible vehicle. */

    /** Item tag. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TagInfo {
        /** True if the item is a kit item. */
        private Boolean kit;
    }

    /** Purchase limit. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PurchaseLimitInfo {

        private Integer minPurchaseLimit;

        private MaxPurchaseLimit maxPurchaseLimit;

        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class MaxPurchaseLimit {
            private Integer purchaseLimit;
        }
    }

    /** Product certification (PH). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CertificationInfo {
        private List<CertificationEntry> certificationList;
    }

    /** One certification record. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CertificationEntry {

        private Integer permitId;

        private String certificationNo;

        private Integer expiryDate;

        private List<CertificationProofEntry> certificationProofs;
    }

    /** One proof document. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CertificationProofEntry {
        private String imageId;
        private Double ratio;
        private String fileName;
        private String imageUrl;
    }

    /** Complaint policy (PL local sellers). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ComplaintPolicy {

        /** ONE_YEAR, TWO_YEARS or OVER_TWO_YEARS. */
        private String warrantyTime;

        private Boolean excludeEntrepreneurWarranty;

        private Long complaintAddressId;

        private String additionalInformation;
    }

    /** Tax information (BR / PL / IN / TW fields). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TaxInfo {

        private String ncm;
        private String diffStateCfop;
        private String csosn;
        private String origin;
        private String cest;
        private String measureUnit;
        private String invoiceOption;
        private String vatRate;
        private String hsCode;
        private String taxCode;
        private Integer taxType;
        private String pis;
        private String cofins;
        private String icmsCst;
        private String pisCofinsCst;
        private String federalStateTaxes;
        private String operationType;
        private String exTipi;
        private String fciNum;
        private String recopiNum;
        private String additionalInfo;
        private GroupItemInfo groupItemInfo;
        private String exportCfop;

        /** Group item info (BR). */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class GroupItemInfo {
            private String groupQtd;
            private String groupUnit;
            private String groupUnitValue;
            private String originalGroupPrice;
            private String groupGtinSscc;
            private String groupGraiGtinSscc;
        }
    }

    /** New description field (extended). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DescriptionInfo {
        private ExtendedDescription extendedDescription;
    }

    /** Extended description. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ExtendedDescription {
        private List<DescriptionFieldEntry> fieldList;
    }

    /** One extended description field. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DescriptionFieldEntry {

        /** text or image. */
        private String fieldType;

        private String text;

        private DescriptionImageInfo imageInfo;

        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class DescriptionImageInfo {
            private String imageId;
            private String imageUrl;
        }
    }

    /** New stock object. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class StockInfoV2 {

        private StockSummaryInfo summaryInfo;

        private List<SellerStockEntry> sellerStock;

        private List<ShopeeStockEntry> shopeeStock;

        private AdvanceStockEntry advanceStock;

        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class SellerStockEntry {
            private String locationId;
            private Integer stock;
            private Boolean ifSaleable;
        }

        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class ShopeeStockEntry {
            private String locationId;
            private Integer stock;
        }

    }
}
