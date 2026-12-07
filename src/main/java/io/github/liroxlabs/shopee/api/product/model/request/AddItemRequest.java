package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.ArrayList;
import java.util.List;

import io.github.liroxlabs.shopee.api.product.model.response.GetItemBaseInfoResult;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.EqualsAndHashCode;

/**
 * Request of {@code v2.product.add_item}
 * ({@code POST /api/v2/product/add_item}).
 *
 * <p>The single-item shape of {@link BatchAddItemRequest}; the nested
 * entries are the same types. The endpoint returns the created item
 * (see {@code AddItemResult}), not a task id.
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
public class AddItemRequest {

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

    /** Normal description; used when description_type is normal. */
    private String description;

    /** normal or extended. */
    private String descriptionType;

    /** Extended description; used when description_type is extended. */
    private GetItemBaseInfoResult.DescriptionInfo descriptionInfo;

    private Long categoryId;

    /** Item images; at least 1 image id. */
    private BatchAddItemRequest.ItemImageEntry image;

    /** Logistic channel settings; at least 1 channel. */
    private List<BatchAddItemRequest.LogisticChannelEntry> logisticInfo;

    /** Item attributes (required for some categories). */
    private List<CertificationAttributeEntry> attributeList;

    /** Pre order setting. */
    private ModelPreOrderEntry preOrder;

    /** Wholesale settings. */
    private List<BatchAddItemRequest.WholesaleEntry> wholesale;

    /** Video upload ids; at most 1. */
    private List<String> videoUploadId;

    /** Brand info. */
    private BatchAddItemRequest.BrandInfoEntry brand;

    /** Dangerous product flag (ID/MY local sellers only): 0 or 1. */
    private Integer itemDangerous;

    /** Tax information (region specific). */
    private BatchAddItemRequest.TaxInfoEntry taxInfo;

    /** Complaint policy (local PL sellers only). */
    private BatchAddItemRequest.ComplaintPolicyEntry complaintPolicy;

    /** Seller stock; at least 1 entry. */
    private List<SellerStockEntry> sellerStock;

    /** GS1 trade item identifier. */
    private String gtinCode;

    /** Category recommendation service id. */
    private String dsCatRcmdId;

    /** Promotion image (only for 3:4 ratio items). */
    private BatchAddItemRequest.ItemImageEntry promotionImages;

    /** Vehicle compatibility info. */
    private BatchAddItemRequest.CompatibilityInfoEntry compatibilityInfo;

    /** Scheduled publish time (Unix seconds); only for UNLIST items. */
    private Long scheduledPublishTime;

    /** Authorised reseller brand id. */
    private Long authorisedBrandId;

    /** Size chart settings. */
    private BatchAddItemRequest.SizeChartInfoEntry sizeChartInfo;

    /** Product certification info (PH specific). */
    private BatchAddItemRequest.CertificationInfoEntry certificationInfo;

    /** Purchase limit info. */
    private BatchAddItemRequest.PurchaseLimitInfoEntry purchaseLimitInfo;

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

    private AddItemRequest(Builder b) {
        this.itemName = b.itemName;
        this.originalPrice = b.originalPrice;
        this.weight = b.weight;
        this.itemStatus = b.itemStatus;
        this.condition = b.condition;
        this.itemSku = b.itemSku;
        this.description = b.description;
        this.descriptionType = b.descriptionType;
        this.descriptionInfo = b.descriptionInfo;
        this.categoryId = b.categoryId;
        this.image = b.image;
        this.logisticInfo = b.logisticInfo == null
                ? null : new ArrayList<BatchAddItemRequest.LogisticChannelEntry>(b.logisticInfo);
        this.attributeList = b.attributeList == null
                ? null : new ArrayList<CertificationAttributeEntry>(b.attributeList);
        this.preOrder = b.preOrder;
        this.wholesale = b.wholesale == null
                ? null : new ArrayList<BatchAddItemRequest.WholesaleEntry>(b.wholesale);
        this.videoUploadId = b.videoUploadId == null
                ? null : new ArrayList<String>(b.videoUploadId);
        this.brand = b.brand;
        this.itemDangerous = b.itemDangerous;
        this.taxInfo = b.taxInfo;
        this.complaintPolicy = b.complaintPolicy;
        this.sellerStock = b.sellerStock == null
                ? null : new ArrayList<SellerStockEntry>(b.sellerStock);
        this.gtinCode = b.gtinCode;
        this.dsCatRcmdId = b.dsCatRcmdId;
        this.promotionImages = b.promotionImages;
        this.compatibilityInfo = b.compatibilityInfo;
        this.scheduledPublishTime = b.scheduledPublishTime;
        this.authorisedBrandId = b.authorisedBrandId;
        this.sizeChartInfo = b.sizeChartInfo;
        this.certificationInfo = b.certificationInfo;
        this.purchaseLimitInfo = b.purchaseLimitInfo;
        this.medicineId = b.medicineId;
        this.sspId = b.sspId;
        this.csspId = b.csspId;
        this.isBcrs = b.isBcrs;
        this.bcrsSetting = b.bcrsSetting;
        this.dimension = b.dimension;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request (null fields omitted). */
    public Object toPayload() {
        return this;
    }

    /**
     * Validates the required fields (same rules as
     * {@code BatchAddItemRequest.BatchAddItemEntry}).
     *
     * @throws IllegalArgumentException when a required field is missing
     */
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
        for (BatchAddItemRequest.LogisticChannelEntry channel : logisticInfo) {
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
            throw new IllegalArgumentException(
                    "videoUploadId accepts at most one entry");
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
            for (BatchAddItemRequest.WholesaleEntry tier : wholesale) {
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
            throw new IllegalArgumentException(
                    "sspId must be greater than 0 when provided");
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String itemName;
        private Double originalPrice;
        private Double weight;
        private String itemStatus;
        private String condition;
        private String itemSku;
        private String description;
        private String descriptionType;
        private GetItemBaseInfoResult.DescriptionInfo descriptionInfo;
        private Long categoryId;
        private BatchAddItemRequest.ItemImageEntry image;
        private List<BatchAddItemRequest.LogisticChannelEntry> logisticInfo;
        private List<CertificationAttributeEntry> attributeList;
        private ModelPreOrderEntry preOrder;
        private List<BatchAddItemRequest.WholesaleEntry> wholesale;
        private List<String> videoUploadId;
        private BatchAddItemRequest.BrandInfoEntry brand;
        private Integer itemDangerous;
        private BatchAddItemRequest.TaxInfoEntry taxInfo;
        private BatchAddItemRequest.ComplaintPolicyEntry complaintPolicy;
        private List<SellerStockEntry> sellerStock;
        private String gtinCode;
        private String dsCatRcmdId;
        private BatchAddItemRequest.ItemImageEntry promotionImages;
        private BatchAddItemRequest.CompatibilityInfoEntry compatibilityInfo;
        private Long scheduledPublishTime;
        private Long authorisedBrandId;
        private BatchAddItemRequest.SizeChartInfoEntry sizeChartInfo;
        private BatchAddItemRequest.CertificationInfoEntry certificationInfo;
        private BatchAddItemRequest.PurchaseLimitInfoEntry purchaseLimitInfo;
        private Long medicineId;
        private Long sspId;
        private Long csspId;
        private Boolean isBcrs;
        private BcrsSettingEntry bcrsSetting;
        private ModelDimensionEntry dimension;

        public Builder itemName(String itemName) {
            this.itemName = itemName;
            return this;
        }

        public Builder originalPrice(Double originalPrice) {
            this.originalPrice = originalPrice;
            return this;
        }

        public Builder weight(Double weight) {
            this.weight = weight;
            return this;
        }

        public Builder itemStatus(String itemStatus) {
            this.itemStatus = itemStatus;
            return this;
        }

        public Builder condition(String condition) {
            this.condition = condition;
            return this;
        }

        public Builder itemSku(String itemSku) {
            this.itemSku = itemSku;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder descriptionType(String descriptionType) {
            this.descriptionType = descriptionType;
            return this;
        }

        public Builder descriptionInfo(
                GetItemBaseInfoResult.DescriptionInfo descriptionInfo) {
            this.descriptionInfo = descriptionInfo;
            return this;
        }

        public Builder categoryId(Long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        public Builder image(BatchAddItemRequest.ItemImageEntry image) {
            this.image = image;
            return this;
        }

        public Builder logisticInfo(
                List<BatchAddItemRequest.LogisticChannelEntry> logisticInfo) {
            this.logisticInfo = logisticInfo;
            return this;
        }

        public Builder attributeList(List<CertificationAttributeEntry> attributeList) {
            this.attributeList = attributeList;
            return this;
        }

        public Builder preOrder(ModelPreOrderEntry preOrder) {
            this.preOrder = preOrder;
            return this;
        }

        public Builder wholesale(List<BatchAddItemRequest.WholesaleEntry> wholesale) {
            this.wholesale = wholesale;
            return this;
        }

        public Builder videoUploadId(List<String> videoUploadId) {
            this.videoUploadId = videoUploadId;
            return this;
        }

        public Builder brand(BatchAddItemRequest.BrandInfoEntry brand) {
            this.brand = brand;
            return this;
        }

        public Builder itemDangerous(Integer itemDangerous) {
            this.itemDangerous = itemDangerous;
            return this;
        }

        public Builder taxInfo(BatchAddItemRequest.TaxInfoEntry taxInfo) {
            this.taxInfo = taxInfo;
            return this;
        }

        public Builder complaintPolicy(BatchAddItemRequest.ComplaintPolicyEntry complaintPolicy) {
            this.complaintPolicy = complaintPolicy;
            return this;
        }

        public Builder sellerStock(List<SellerStockEntry> sellerStock) {
            this.sellerStock = sellerStock;
            return this;
        }

        public Builder gtinCode(String gtinCode) {
            this.gtinCode = gtinCode;
            return this;
        }

        public Builder dsCatRcmdId(String dsCatRcmdId) {
            this.dsCatRcmdId = dsCatRcmdId;
            return this;
        }

        public Builder promotionImages(BatchAddItemRequest.ItemImageEntry promotionImages) {
            this.promotionImages = promotionImages;
            return this;
        }

        public Builder compatibilityInfo(
                BatchAddItemRequest.CompatibilityInfoEntry compatibilityInfo) {
            this.compatibilityInfo = compatibilityInfo;
            return this;
        }

        public Builder scheduledPublishTime(Long scheduledPublishTime) {
            this.scheduledPublishTime = scheduledPublishTime;
            return this;
        }

        public Builder authorisedBrandId(Long authorisedBrandId) {
            this.authorisedBrandId = authorisedBrandId;
            return this;
        }

        public Builder sizeChartInfo(BatchAddItemRequest.SizeChartInfoEntry sizeChartInfo) {
            this.sizeChartInfo = sizeChartInfo;
            return this;
        }

        public Builder certificationInfo(
                BatchAddItemRequest.CertificationInfoEntry certificationInfo) {
            this.certificationInfo = certificationInfo;
            return this;
        }

        public Builder purchaseLimitInfo(
                BatchAddItemRequest.PurchaseLimitInfoEntry purchaseLimitInfo) {
            this.purchaseLimitInfo = purchaseLimitInfo;
            return this;
        }

        public Builder medicineId(Long medicineId) {
            this.medicineId = medicineId;
            return this;
        }

        public Builder sspId(Long sspId) {
            this.sspId = sspId;
            return this;
        }

        public Builder csspId(Long csspId) {
            this.csspId = csspId;
            return this;
        }

        public Builder isBcrs(Boolean isBcrs) {
            this.isBcrs = isBcrs;
            return this;
        }

        public Builder bcrsSetting(BcrsSettingEntry bcrsSetting) {
            this.bcrsSetting = bcrsSetting;
            return this;
        }

        public Builder dimension(ModelDimensionEntry dimension) {
            this.dimension = dimension;
            return this;
        }

        public AddItemRequest build() {
            AddItemRequest request = new AddItemRequest(this);
            request.validate();
            return request;
        }
    }
}