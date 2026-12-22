package io.github.liroxlabs.shopee.api.product.model.request;

import io.github.liroxlabs.shopee.api.product.model.response.GetItemBaseInfoResult;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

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
@Builder(builderClassName = "Builder")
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

    private UpdateItemRequest(
            Long itemId,
            String itemName,
            String description,
            String descriptionType,
            GetItemBaseInfoResult.DescriptionInfo descriptionInfo,
            Double weight,
            Long categoryId,
            String itemStatus,
            String condition,
            String itemSku,
            BatchAddItemRequest.ItemImageEntry image,
            List<CertificationAttributeEntry> attributeList,
            ModelPreOrderEntry preOrder,
            List<BatchAddItemRequest.WholesaleEntry> wholesale,
            List<String> videoUploadId,
            BatchAddItemRequest.BrandInfoEntry brand,
            Integer itemDangerous,
            BatchAddItemRequest.TaxInfoEntry taxInfo,
            BatchAddItemRequest.ComplaintPolicyEntry complaintPolicy,
            String gtinCode,
            String dsCatRcmdId,
            BatchAddItemRequest.ItemImageEntry promotionImages,
            BatchAddItemRequest.CompatibilityInfoEntry compatibilityInfo,
            ModelDimensionEntry dimension,
            Long scheduledPublishTime,
            Long authorisedBrandId,
            BatchAddItemRequest.SizeChartInfoEntry sizeChartInfo,
            BatchAddItemRequest.CertificationInfoEntry certificationInfo,
            BatchAddItemRequest.PurchaseLimitInfoEntry purchaseLimitInfo,
            Long medicineId,
            Boolean isBcrs,
            BcrsSettingEntry bcrsSetting) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.description = description;
        this.descriptionType = descriptionType;
        this.descriptionInfo = descriptionInfo;
        this.weight = weight;
        this.categoryId = categoryId;
        this.itemStatus = itemStatus;
        this.condition = condition;
        this.itemSku = itemSku;
        this.image = image;
        this.attributeList = attributeList == null
                ? null : new ArrayList<CertificationAttributeEntry>(attributeList);
        this.preOrder = preOrder;
        this.wholesale = wholesale == null
                ? null : new ArrayList<BatchAddItemRequest.WholesaleEntry>(wholesale);
        this.videoUploadId = videoUploadId == null
                ? null : new ArrayList<String>(videoUploadId);
        this.brand = brand;
        this.itemDangerous = itemDangerous;
        this.taxInfo = taxInfo;
        this.complaintPolicy = complaintPolicy;
        this.gtinCode = gtinCode;
        this.dsCatRcmdId = dsCatRcmdId;
        this.promotionImages = promotionImages;
        this.compatibilityInfo = compatibilityInfo;
        this.dimension = dimension;
        this.scheduledPublishTime = scheduledPublishTime;
        this.authorisedBrandId = authorisedBrandId;
        this.sizeChartInfo = sizeChartInfo;
        this.certificationInfo = certificationInfo;
        this.purchaseLimitInfo = purchaseLimitInfo;
        this.medicineId = medicineId;
        this.isBcrs = isBcrs;
        this.bcrsSetting = bcrsSetting;
        validate();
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
}