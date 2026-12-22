package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import io.github.liroxlabs.shopee.api.globalproduct.model.common.PreOrderEntry;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.global_product.update_global_item}: update a
 * global item. Only {@code global_item_id} is required per the official
 * spec; the remaining fields update the fields they are present for.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateGlobalItemRequest {

    /** Allowed {@code description_type} values. */
    public static final List<String> DESCRIPTION_TYPES =
            Arrays.asList("normal", "extended");

    /** Id of global item (required). */
    private Long globalItemId;

    /** Category id of global item. */
    private Long categoryId;

    /** Name of global item. */
    private String globalItemName;

    /** Description of global item. */
    private String description;

    /** Sku of global item. */
    private String globalItemSku;

    /** Weight of global item in KG. */
    private Float weight;

    /** Dimension information of global item. */
    private DimensionEntry dimension;

    /** Preorder information of global item. */
    private PreOrderEntry preOrder;

    /** Condition of global item, "NEW" or "USED". */
    private String condition;

    /** Image information of global item. */
    private ImageInfoEntry image;

    /** Video upload ids. */
    private List<String> videoUploadId;

    /** Brand of global item. */
    private BrandEntry brand;

    /** Item attributes. */
    private List<AttributeEntry> attributeList;

    /** New description field (whitelist sellers only). */
    private DescriptionInfoEntry descriptionInfo;

    /** "normal" or "extended". */
    private String descriptionType;

    /** Size chart information. */
    private SizeChartInfoEntry sizeChartInfo;

    private UpdateGlobalItemRequest(
            Long globalItemId,
            Long categoryId,
            String globalItemName,
            String description,
            String globalItemSku,
            Float weight,
            DimensionEntry dimension,
            PreOrderEntry preOrder,
            String condition,
            ImageInfoEntry image,
            List<String> videoUploadId,
            BrandEntry brand,
            List<AttributeEntry> attributeList,
            DescriptionInfoEntry descriptionInfo,
            String descriptionType,
            SizeChartInfoEntry sizeChartInfo) {
        this.globalItemId = globalItemId;
        this.categoryId = categoryId;
        this.globalItemName = globalItemName;
        this.description = description;
        this.globalItemSku = globalItemSku;
        this.weight = weight;
        this.dimension = dimension;
        this.preOrder = preOrder;
        this.condition = condition;
        this.image = image;
        this.videoUploadId = videoUploadId;
        this.brand = brand;
        this.attributeList = attributeList;
        this.descriptionInfo = descriptionInfo;
        this.descriptionType = descriptionType;
        this.sizeChartInfo = sizeChartInfo;
        validate();
    }

    /** JSON payload of the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("global_item_id", globalItemId);
        if (categoryId != null) {
            m.put("category_id", categoryId);
        }
        if (globalItemName != null) {
            m.put("global_item_name", globalItemName);
        }
        if (description != null) {
            m.put("description", description);
        }
        if (globalItemSku != null) {
            m.put("global_item_sku", globalItemSku);
        }
        if (weight != null) {
            m.put("weight", weight);
        }
        if (dimension != null) {
            m.put("dimension", dimension);
        }
        if (preOrder != null) {
            m.put("pre_order", preOrder);
        }
        if (condition != null) {
            m.put("condition", condition);
        }
        if (image != null) {
            m.put("image", image);
        }
        if (videoUploadId != null) {
            m.put("video_upload_id", videoUploadId);
        }
        if (brand != null) {
            m.put("brand", brand);
        }
        if (attributeList != null) {
            m.put("attribute_list", attributeList);
        }
        if (descriptionInfo != null) {
            m.put("description_info", descriptionInfo);
        }
        if (descriptionType != null) {
            m.put("description_type", descriptionType);
        }
        if (sizeChartInfo != null) {
            m.put("size_chart_info", sizeChartInfo);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (globalItemId == null) {
            throw new IllegalArgumentException("globalItemId is required");
        }
        if (descriptionType != null
                && !DESCRIPTION_TYPES.contains(descriptionType)) {
            throw new IllegalArgumentException(
                    "descriptionType must be one of " + DESCRIPTION_TYPES);
        }
    }
}
