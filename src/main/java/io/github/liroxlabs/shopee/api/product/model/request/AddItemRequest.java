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
@Builder(builderClassName = "Builder")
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

    private AddItemRequest(
            String itemName,
            Double originalPrice,
            Double weight,
            String itemStatus,
            String condition,
            String itemSku,
            String description,
            String descriptionType,
            GetItemBaseInfoResult.DescriptionInfo descriptionInfo,
            Long categoryId,
            BatchAddItemRequest.ItemImageEntry image,
            List<BatchAddItemRequest.LogisticChannelEntry> logisticInfo,
            List<CertificationAttributeEntry> attributeList,
            ModelPreOrderEntry preOrder,
            List<BatchAddItemRequest.WholesaleEntry> wholesale,
            List<String> videoUploadId,
            BatchAddItemRequest.BrandInfoEntry brand,
            Integer itemDangerous,
            BatchAddItemRequest.TaxInfoEntry taxInfo,
            BatchAddItemRequest.ComplaintPolicyEntry complaintPolicy,
            List<SellerStockEntry> sellerStock,
            String gtinCode,
            String dsCatRcmdId,
            BatchAddItemRequest.ItemImageEntry promotionImages,
            BatchAddItemRequest.CompatibilityInfoEntry compatibilityInfo,
            Long scheduledPublishTime,
            Long authorisedBrandId,
            BatchAddItemRequest.SizeChartInfoEntry sizeChartInfo,
            BatchAddItemRequest.CertificationInfoEntry certificationInfo,
            BatchAddItemRequest.PurchaseLimitInfoEntry purchaseLimitInfo,
            Long medicineId,
            Long sspId,
            Long csspId,
            Boolean isBcrs,
            BcrsSettingEntry bcrsSetting,
            ModelDimensionEntry dimension) {
        this.itemName = itemName;
        this.originalPrice = originalPrice;
        this.weight = weight;
        this.itemStatus = itemStatus;
        this.condition = condition;
        this.itemSku = itemSku;
        this.description = description;
        this.descriptionType = descriptionType;
        this.descriptionInfo = descriptionInfo;
        this.categoryId = categoryId;
        this.image = image;
        this.logisticInfo = logisticInfo == null
                ? null : new ArrayList<BatchAddItemRequest.LogisticChannelEntry>(logisticInfo);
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
        this.sellerStock = sellerStock == null
                ? null : new ArrayList<SellerStockEntry>(sellerStock);
        this.gtinCode = gtinCode;
        this.dsCatRcmdId = dsCatRcmdId;
        this.promotionImages = promotionImages;
        this.compatibilityInfo = compatibilityInfo;
        this.scheduledPublishTime = scheduledPublishTime;
        this.authorisedBrandId = authorisedBrandId;
        this.sizeChartInfo = sizeChartInfo;
        this.certificationInfo = certificationInfo;
        this.purchaseLimitInfo = purchaseLimitInfo;
        this.medicineId = medicineId;
        this.sspId = sspId;
        this.csspId = csspId;
        this.isBcrs = isBcrs;
        this.bcrsSetting = bcrsSetting;
        this.dimension = dimension;
        validate();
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
}