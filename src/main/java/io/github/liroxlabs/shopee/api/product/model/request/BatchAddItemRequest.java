package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.ArrayList;
import java.util.List;

import io.github.liroxlabs.shopee.api.product.model.response.GetItemBaseInfoResult;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.product.model.common.VehicleInfoEntry;

/**
 * Request of {@code v2.product.batch_add_item}
 * ({@code POST /api/v2/product/batch_add_item}).
 *
 * <p>The doc tree marks almost every sub-field REQUIRED; the fields are
 * region/category specific (the doc itself notes attribute_list is
 * "optional depending on the specific attribute under different
 * categories"). The core fields are validated, the region specific ones
 * are left to the server.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BatchAddItemRequest {

    /** Items to add; size between 1 and 100. */
    private List<BatchAddItemEntry> itemList;

    private BatchAddItemRequest(Builder b) {
        this.itemList = b.itemList == null
                ? null : new ArrayList<BatchAddItemEntry>(b.itemList);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request (null fields omitted). */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (itemList == null || itemList.isEmpty()) {
            throw new IllegalArgumentException("itemList is required");
        }
        if (itemList.size() > 100) {
            throw new IllegalArgumentException("itemList must contain at most 100 items");
        }
        for (BatchAddItemEntry item : itemList) {
            if (item == null) {
                throw new IllegalArgumentException("itemList must not contain null entries");
            }
            item.validate();
        }
    }

    /** One item to add. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class BatchAddItemEntry {

        /** Item name. */
        private String itemName;

        /** Item price, must be greater than 0. */
        private Double originalPrice;

        /** Item weight in KG. */
        private Double weight;

        /** Item status: NORMAL or UNLIST. */
        private String itemStatus;

        /** Condition of the item: NEW or USED. */
        private String condition;

        /** Item sku tag. */
        private String itemSku;

        /**
         * Normal description; used when description_type is normal.
         */
        private String description;

        /** normal or extended. */
        private String descriptionType;

        /**
         * Extended description; used when description_type is extended
         * (same shape as the response field of get_item_base_info).
         */
        private GetItemBaseInfoResult.DescriptionInfo descriptionInfo;

        private Long categoryId;

        /** Item images; at least 1 image id. */
        private ItemImageEntry image;

        /** Logistic channel settings; at least 1 channel. */
        private List<LogisticChannelEntry> logisticInfo;

        /** Item attributes (required for some categories). */
        private List<CertificationAttributeEntry> attributeList;

        /** Pre order setting. */
        private ModelPreOrderEntry preOrder;

        /** Wholesale settings. */
        private List<WholesaleEntry> wholesale;

        /** Video upload ids; at most 1. */
        private List<String> videoUploadId;

        /** Brand info. */
        private BrandInfoEntry brand;

        /** Dangerous product flag (ID/MY local sellers only): 0 or 1. */
        private Integer itemDangerous;

        /** Tax information (region specific). */
        private TaxInfoEntry taxInfo;

        /** Complaint policy (local PL sellers only). */
        private ComplaintPolicyEntry complaintPolicy;

        /** Seller stock; at least 1 entry. */
        private List<SellerStockEntry> sellerStock;

        /** GS1 trade item identifier. */
        private String gtinCode;

        /** Category recommendation service id. */
        private String dsCatRcmdId;

        /** Promotion image (only for 3:4 ratio items). */
        private ItemImageEntry promotionImages;

        /** Vehicle compatibility info. */
        private CompatibilityInfoEntry compatibilityInfo;

        /**
         * Scheduled publish time (Unix seconds); only for UNLIST items.
         */
        private Long scheduledPublishTime;

        /** Authorised reseller brand id. */
        private Long authorisedBrandId;

        /** Size chart settings. */
        private SizeChartInfoEntry sizeChartInfo;

        /** Product certification info (PH specific). */
        private CertificationInfoEntry certificationInfo;

        /** Purchase limit info. */
        private PurchaseLimitInfoEntry purchaseLimitInfo;

        /** Standardized medicine id (ID local sellers only). */
        private Long medicineId;

        /** SSP id to associate with the default model (&gt; 0 when provided). */
        private Long sspId;

        /** CSSP id to associate with the default model (&gt; 0 when provided). */
        private Long csspId;

        /** Whether the item is subject to BCRS. */
        private Boolean isBcrs;

        /** BCRS container settings of the default model. */
        private BcrsSettingEntry bcrsSetting;

        /** Item dimension. */
        private ModelDimensionEntry dimension;

        public void validate() {
            if (itemName == null || itemName.isEmpty()) {
                throw new IllegalArgumentException("itemName is required");
            }
            if (originalPrice == null || originalPrice <= 0) {
                throw new IllegalArgumentException("originalPrice must be greater than 0");
            }
            if (weight == null || weight <= 0) {
                throw new IllegalArgumentException("weight must be greater than 0");
            }
            if (itemStatus == null || itemStatus.isEmpty()) {
                throw new IllegalArgumentException("itemStatus is required");
            }
            if (!"NORMAL".equals(itemStatus) && !"UNLIST".equals(itemStatus)) {
                throw new IllegalArgumentException(
                        "itemStatus must be NORMAL or UNLIST, was: " + itemStatus);
            }
            if (condition == null || condition.isEmpty()) {
                throw new IllegalArgumentException("condition is required");
            }
            if (!"NEW".equals(condition) && !"USED".equals(condition)) {
                throw new IllegalArgumentException(
                        "condition must be NEW or USED, was: " + condition);
            }
            if (categoryId == null) {
                throw new IllegalArgumentException("categoryId is required");
            }
            if (image == null) {
                throw new IllegalArgumentException("image is required");
            }
            image.validate();
            if (logisticInfo == null || logisticInfo.isEmpty()) {
                throw new IllegalArgumentException("logisticInfo must not be empty");
            }
            for (LogisticChannelEntry channel : logisticInfo) {
                if (channel == null) {
                    throw new IllegalArgumentException(
                            "logisticInfo must not contain null entries");
                }
                channel.validate();
            }
            if (sellerStock == null || sellerStock.isEmpty()) {
                throw new IllegalArgumentException("sellerStock must not be empty");
            }
            for (SellerStockEntry stock : sellerStock) {
                if (stock == null) {
                    throw new IllegalArgumentException(
                            "sellerStock must not contain null entries");
                }
                stock.validate();
            }
            // description vs extended description, like kit items
            if ("extended".equals(descriptionType)) {
                if (descriptionInfo == null) {
                    throw new IllegalArgumentException(
                            "descriptionInfo is required when descriptionType is extended");
                }
            } else {
                if (description == null || description.isEmpty()) {
                    throw new IllegalArgumentException(
                            "description is required when descriptionType is not extended");
                }
                if (descriptionType != null
                        && !"normal".equals(descriptionType)
                        && !"extended".equals(descriptionType)) {
                    throw new IllegalArgumentException(
                            "descriptionType must be normal or extended, was: "
                                    + descriptionType);
                }
            }
            if (videoUploadId != null && videoUploadId.size() > 1) {
                throw new IllegalArgumentException("videoUploadId accepts at most one entry");
            }
            if (preOrder != null) {
                preOrder.validate();
            }
            if (attributeList != null) {
                for (CertificationAttributeEntry attribute : attributeList) {
                    if (attribute == null) {
                        throw new IllegalArgumentException(
                                "attributeList must not contain null entries");
                    }
                    attribute.validate();
                }
            }
            if (wholesale != null) {
                for (WholesaleEntry tier : wholesale) {
                    if (tier == null) {
                        throw new IllegalArgumentException(
                                "wholesale must not contain null entries");
                    }
                    tier.validate();
                }
            }
            if (brand != null) {
                brand.validate();
            }
            if (taxInfo != null) {
                taxInfo.validate();
            }
            if (complaintPolicy != null) {
                complaintPolicy.validate();
            }
            if (sspId != null && sspId <= 0) {
                throw new IllegalArgumentException("sspId must be greater than 0 when provided");
            }
            if (csspId != null && csspId <= 0) {
                throw new IllegalArgumentException(
                        "csspId must be greater than 0 when provided");
            }
            if (isBcrs != null && isBcrs && bcrsSetting == null) {
                throw new IllegalArgumentException(
                        "bcrsSetting is required when isBcrs is true");
            }
            if (bcrsSetting != null) {
                bcrsSetting.validate();
            }
            if (dimension != null) {
                dimension.validate();
            }
            if (promotionImages != null) {
                promotionImages.validate();
            }
            if (compatibilityInfo != null) {
                compatibilityInfo.validate();
            }
            if (sizeChartInfo != null) {
                sizeChartInfo.validate();
            }
            if (certificationInfo != null) {
                certificationInfo.validate();
            }
            if (purchaseLimitInfo != null) {
                purchaseLimitInfo.validate();
            }
        }
    }

    /** Item images. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class ItemImageEntry {

        /** Image ids; at least 1. */
        private List<String> imageIdList;

        /** Image ratio: "1:1" (default) or "3:4". */
        private String imageRatio;

        public void validate() {
            if (imageIdList == null || imageIdList.isEmpty()) {
                throw new IllegalArgumentException("imageIdList must not be empty");
            }
        }
    }

    /** One logistic channel setting. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class LogisticChannelEntry {

        private Long logisticId;

        private Boolean enabled;

        /** Shipping fee (needed when fee_type = CUSTOM_PRICE). */
        private Double shippingFee;

        private Long sizeId;

        private Boolean isFree;

        public void validate() {
            if (logisticId == null) {
                throw new IllegalArgumentException("logisticId is required");
            }
            if (enabled == null) {
                throw new IllegalArgumentException("enabled is required");
            }
        }
    }

    /** One wholesale tier. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class WholesaleEntry {

        private Integer minCount;

        private Integer maxCount;

        private Double unitPrice;

        public void validate() {
            if (minCount == null || maxCount == null) {
                throw new IllegalArgumentException(
                        "minCount and maxCount are required for wholesale tiers");
            }
            if (minCount < 1 || maxCount < minCount) {
                throw new IllegalArgumentException(
                        "wholesale maxCount must be >= minCount >= 1");
            }
            if (unitPrice == null || unitPrice <= 0) {
                throw new IllegalArgumentException("unitPrice must be greater than 0");
            }
        }
    }

    /** Brand of the item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class BrandInfoEntry {

        private Long brandId;

        private String originalBrandName;

        public void validate() {
            if (brandId == null) {
                throw new IllegalArgumentException("brandId is required");
            }
            if (originalBrandName == null || originalBrandName.isEmpty()) {
                throw new IllegalArgumentException("originalBrandName is required");
            }
        }
    }

    /** Tax information (region specific fields). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class TaxInfoEntry {

        private String ncm;

        private String sameStateCfop;

        private String diffStateCfop;

        private String csosn;

        private String origin;

        private String cest;

        private String measureUnit;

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

        private GroupItemInfoEntry groupItemInfo;

        private String exportCfop;

        /** VAT rate, e.g. "10.5%" (AR region). */
        private String vatRate;

        /**
         * Invoice option (PL): NO_INVOICES / VAT_MARGIN_SCHEME_INVOICES /
         * VAT_INVOICES / NON_VAT_INVOICES.
         */
        private String invoiceOption;

        /** HS Code (IN region). */
        private String hsCode;

        /** Tax Code (IN region). */
        private String taxCode;

        public void validate() {
            if (groupItemInfo != null) {
                groupItemInfo.validate();
            }
        }
    }

    /** Group item info (BR shop only). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class GroupItemInfoEntry {

        private String groupQtd;

        private String groupUnit;

        private String groupUnitValue;

        private String originalGroupPrice;

        private String groupGtinSscc;

        private String groupGraiGtinSscc;

        public void validate() {
            if (groupQtd == null || groupQtd.isEmpty()) {
                throw new IllegalArgumentException("groupQtd is required");
            }
            if (groupUnit == null || groupUnit.isEmpty()) {
                throw new IllegalArgumentException("groupUnit is required");
            }
        }
    }

    /** Complaint policy (local PL sellers only). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class ComplaintPolicyEntry {

        /** ONE_YEAR / TWO_YEARS / OVER_TWO_YEARS. */
        private String warrantyTime;

        private Boolean excludeEntrepreneurWarranty;

        private Long complaintAddressId;

        private String additionalInformation;

        public void validate() {
            if (warrantyTime == null || warrantyTime.isEmpty()) {
                throw new IllegalArgumentException("warrantyTime is required");
            }
            if (excludeEntrepreneurWarranty == null) {
                throw new IllegalArgumentException(
                        "excludeEntrepreneurWarranty is required");
            }
        }
    }

    /** Vehicle compatibility of the item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class CompatibilityInfoEntry {

        private List<VehicleInfoEntry> vehicleInfoList;

        public void validate() {
            if (vehicleInfoList == null || vehicleInfoList.isEmpty()) {
                throw new IllegalArgumentException("vehicleInfoList must not be empty");
            }
            for (VehicleInfoEntry vehicle : vehicleInfoList) {
                if (vehicle == null) {
                    throw new IllegalArgumentException(
                            "vehicleInfoList must not contain null entries");
                }
                vehicle.validate();
            }
        }
    }

    /** One vehicle (brand/model/year/version ids). */

    /** Size chart settings of the item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class SizeChartInfoEntry {

        /** Image size chart id ("" to remove). */
        private String sizeChart;

        /** Template size chart id (0 to remove). */
        private Long sizeChartId;

        public void validate() {
            if (sizeChart == null && sizeChartId == null) {
                throw new IllegalArgumentException(
                        "either sizeChart or sizeChartId is required");
            }
        }
    }

    /** Product certification info (PH specific). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class CertificationInfoEntry {

        private List<CertificationRecordEntry> certificationList;

        public void validate() {
            if (certificationList == null || certificationList.isEmpty()) {
                throw new IllegalArgumentException("certificationList must not be empty");
            }
            for (CertificationRecordEntry record : certificationList) {
                if (record == null) {
                    throw new IllegalArgumentException(
                            "certificationList must not contain null entries");
                }
                record.validate();
            }
        }
    }

    /** One certification record. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class CertificationRecordEntry {

        private String certificationNo;

        /** Permit id from get_product_certification_rule. */
        private Long permitId;

        /** Expiry timestamp (required for PH). */
        private Integer expiryDate;

        private List<CertificationProofEntry> certificationProofs;

        public void validate() {
            if (certificationNo == null || certificationNo.isEmpty()) {
                throw new IllegalArgumentException("certificationNo is required");
            }
            if (permitId == null) {
                throw new IllegalArgumentException("permitId is required");
            }
            if (certificationProofs != null) {
                for (CertificationProofEntry proof : certificationProofs) {
                    if (proof == null) {
                        throw new IllegalArgumentException(
                                "certificationProofs must not contain null entries");
                    }
                    proof.validate();
                }
            }
        }
    }

    /** One certification proof file. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class CertificationProofEntry {

        private String fileName;

        private Long imageId;

        /** Image width / height; 0.75 works as a default. */
        private Double ratio;

        public void validate() {
            if (fileName == null || fileName.isEmpty()) {
                throw new IllegalArgumentException("fileName is required");
            }
            if (imageId == null) {
                throw new IllegalArgumentException("imageId is required");
            }
        }
    }

    /** Purchase limit of the item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @lombok.Builder
    public static class PurchaseLimitInfoEntry {

        private Integer minPurchaseLimit;

        private BatchPublishItemToOutletShopRequest.MaxPurchaseLimitEntry maxPurchaseLimit;

        public void validate() {
            if (minPurchaseLimit == null) {
                throw new IllegalArgumentException("minPurchaseLimit is required");
            }
            if (maxPurchaseLimit == null) {
                throw new IllegalArgumentException("maxPurchaseLimit is required");
            }
            maxPurchaseLimit.validate();
        }
    }

    public static final class Builder {

        private List<BatchAddItemEntry> itemList;

        /** Required: items to add, at most 100. */
        public Builder itemList(List<BatchAddItemEntry> itemList) {
            this.itemList = itemList;
            return this;
        }

        public BatchAddItemRequest build() {
            BatchAddItemRequest request = new BatchAddItemRequest(this);
            request.validate();
            return request;
        }
    }
}

