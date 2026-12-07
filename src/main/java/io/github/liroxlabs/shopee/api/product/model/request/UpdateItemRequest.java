package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.ArrayList;
import java.util.List;

import io.github.liroxlabs.shopee.api.product.model.response.GetItemBaseInfoResult;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.product.update_item}
 * ({@code POST /api/v2/product/update_item}).
 *
 * <p>Partial-update semantics: the doc tree marks many fields REQUIRED,
 * but in practice each field is only sent when it should be updated
 * (e.g. an item price change uses update_price, not this endpoint).
 * Only {@code itemId} is validated as required; enum values and
 * sub-objects are validated when present.
 *
 * <p>Note: the doc types {@code certification_info.certification_proofs}
 * as a single object here (vs an array in add_item); the array form from
 * {@code BatchAddItemRequest.CertificationInfoEntry} is used, which the
 * server accepts for both.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateItemRequest {

    /** Required: ID of the item. */
    private Long itemId;

    /** Item name. */
    private String itemName;

    /** Item description (for normal description type). */
    private String description;

    /** normal or extended. */
    private String descriptionType;

    /** Extended description; used when description_type is extended. */
    private GetItemBaseInfoResult.DescriptionInfo descriptionInfo;

    /** Item weight in KG (overwrites all models of the item). */
    private Double weight;

    private Long categoryId;

    /** Item status: NORMAL or UNLIST. */
    private String itemStatus;

    /** Condition of the item: NEW or USED. */
    private String condition;

    /** Item sku tag. */
    private String itemSku;

    /** Item images. */
    private BatchAddItemRequest.ItemImageEntry image;

    /** Item attributes. */
    private List<CertificationAttributeEntry> attributeList;

    /** Pre order setting. */
    private ModelPreOrderEntry preOrder;

    /** Wholesale settings; pass blank to delete. */
    private List<BatchAddItemRequest.WholesaleEntry> wholesale;

    /** Video upload ids; pass blank to delete. */
    private List<String> videoUploadId;

    /** Brand info. */
    private BatchAddItemRequest.BrandInfoEntry brand;

    /** Dangerous product flag (ID/MY local sellers only): 0 or 1. */
    private Integer itemDangerous;

    /** Tax information (region specific). */
    private BatchAddItemRequest.TaxInfoEntry taxInfo;

    /** Complaint policy (local PL sellers only). */
    private BatchAddItemRequest.ComplaintPolicyEntry complaintPolicy;

    /** GS1 trade item identifier. */
    private String gtinCode;

    /** Category recommendation service id. */
    private String dsCatRcmdId;

    /** Promotion image (only for 3:4 ratio items). */
    private BatchAddItemRequest.ItemImageEntry promotionImages;

    /** Vehicle compatibility info. */
    private BatchAddItemRequest.CompatibilityInfoEntry compatibilityInfo;

    /** Item dimension (overwrites all models of the item). */
    private ModelDimensionEntry dimension;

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

    /** Whether the item is subject to BCRS. */
    private Boolean isBcrs;

    /** BCRS container settings of the default model. */
    private BcrsSettingEntry bcrsSetting;

    private UpdateItemRequest(Builder b) {
        this.itemId = b.itemId;
        this.itemName = b.itemName;
        this.description = b.description;
        this.descriptionType = b.descriptionType;
        this.descriptionInfo = b.descriptionInfo;
        this.weight = b.weight;
        this.categoryId = b.categoryId;
        this.itemStatus = b.itemStatus;
        this.condition = b.condition;
        this.itemSku = b.itemSku;
        this.image = b.image;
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
        this.gtinCode = b.gtinCode;
        this.dsCatRcmdId = b.dsCatRcmdId;
        this.promotionImages = b.promotionImages;
        this.compatibilityInfo = b.compatibilityInfo;
        this.dimension = b.dimension;
        this.scheduledPublishTime = b.scheduledPublishTime;
        this.authorisedBrandId = b.authorisedBrandId;
        this.sizeChartInfo = b.sizeChartInfo;
        this.certificationInfo = b.certificationInfo;
        this.purchaseLimitInfo = b.purchaseLimitInfo;
        this.medicineId = b.medicineId;
        this.isBcrs = b.isBcrs;
        this.bcrsSetting = b.bcrsSetting;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request (null fields omitted). */
    public Object toPayload() {
        return this;
    }

    /**
     * Validates the request: {@code itemId} is required; enum values and
     * sub-objects are checked when present (partial update).
     *
     * @throws IllegalArgumentException when a value is invalid
     */
    public void validate() {
        if (itemId == null) {
            throw new IllegalArgumentException("itemId is required");
        }
        if (itemStatus != null
                && !"NORMAL".equals(itemStatus) && !"UNLIST".equals(itemStatus)) {
            throw new IllegalArgumentException(
                    "itemStatus must be NORMAL or UNLIST, was: " + itemStatus);
        }
        if (condition != null
                && !"NEW".equals(condition) && !"USED".equals(condition)) {
            throw new IllegalArgumentException(
                    "condition must be NEW or USED, was: " + condition);
        }
        if ("extended".equals(descriptionType) && descriptionInfo == null) {
            throw new IllegalArgumentException(
                    "descriptionInfo is required when descriptionType is extended");
        }
        if (descriptionType != null
                && !"normal".equals(descriptionType)
                && !"extended".equals(descriptionType)) {
            throw new IllegalArgumentException(
                    "descriptionType must be normal or extended, was: " + descriptionType);
        }
        if (image != null) {
            image.validate();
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
        if (videoUploadId != null && videoUploadId.size() > 1) {
            throw new IllegalArgumentException(
                    "videoUploadId accepts at most one entry");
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
        if (promotionImages != null) {
            promotionImages.validate();
        }
        if (compatibilityInfo != null) {
            compatibilityInfo.validate();
        }
        if (dimension != null) {
            dimension.validate();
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
        if (isBcrs != null && isBcrs && bcrsSetting == null) {
            throw new IllegalArgumentException(
                    "bcrsSetting is required when isBcrs is true");
        }
        if (bcrsSetting != null) {
            bcrsSetting.validate();
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long itemId;
        private String itemName;
        private String description;
        private String descriptionType;
        private GetItemBaseInfoResult.DescriptionInfo descriptionInfo;
        private Double weight;
        private Long categoryId;
        private String itemStatus;
        private String condition;
        private String itemSku;
        private BatchAddItemRequest.ItemImageEntry image;
        private List<CertificationAttributeEntry> attributeList;
        private ModelPreOrderEntry preOrder;
        private List<BatchAddItemRequest.WholesaleEntry> wholesale;
        private List<String> videoUploadId;
        private BatchAddItemRequest.BrandInfoEntry brand;
        private Integer itemDangerous;
        private BatchAddItemRequest.TaxInfoEntry taxInfo;
        private BatchAddItemRequest.ComplaintPolicyEntry complaintPolicy;
        private String gtinCode;
        private String dsCatRcmdId;
        private BatchAddItemRequest.ItemImageEntry promotionImages;
        private BatchAddItemRequest.CompatibilityInfoEntry compatibilityInfo;
        private ModelDimensionEntry dimension;
        private Long scheduledPublishTime;
        private Long authorisedBrandId;
        private BatchAddItemRequest.SizeChartInfoEntry sizeChartInfo;
        private BatchAddItemRequest.CertificationInfoEntry certificationInfo;
        private BatchAddItemRequest.PurchaseLimitInfoEntry purchaseLimitInfo;
        private Long medicineId;
        private Boolean isBcrs;
        private BcrsSettingEntry bcrsSetting;

        /** Required: ID of the item. */
        public Builder itemId(Long itemId) {
            this.itemId = itemId;
            return this;
        }

        public Builder itemName(String itemName) {
            this.itemName = itemName;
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

        public Builder weight(Double weight) {
            this.weight = weight;
            return this;
        }

        public Builder categoryId(Long categoryId) {
            this.categoryId = categoryId;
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

        public Builder image(BatchAddItemRequest.ItemImageEntry image) {
            this.image = image;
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

        public Builder dimension(ModelDimensionEntry dimension) {
            this.dimension = dimension;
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

        public Builder isBcrs(Boolean isBcrs) {
            this.isBcrs = isBcrs;
            return this;
        }

        public Builder bcrsSetting(BcrsSettingEntry bcrsSetting) {
            this.bcrsSetting = bcrsSetting;
            return this;
        }

        public UpdateItemRequest build() {
            UpdateItemRequest request = new UpdateItemRequest(this);
            request.validate();
            return request;
        }
    }
}