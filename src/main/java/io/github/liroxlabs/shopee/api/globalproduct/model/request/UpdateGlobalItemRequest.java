package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.globalproduct.model.common.PreOrderEntry;

/**
 * Request of {@code v2.global_product.update_global_item}: update a
 * global item. Only {@code global_item_id} is required per the official
 * spec; the remaining fields update the fields they are present for.
 */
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

    private UpdateGlobalItemRequest(Builder b) {
        this.globalItemId = b.globalItemId;
        this.categoryId = b.categoryId;
        this.globalItemName = b.globalItemName;
        this.description = b.description;
        this.globalItemSku = b.globalItemSku;
        this.weight = b.weight;
        this.dimension = b.dimension;
        this.preOrder = b.preOrder;
        this.condition = b.condition;
        this.image = b.image;
        this.videoUploadId = b.videoUploadId;
        this.brand = b.brand;
        this.attributeList = b.attributeList;
        this.descriptionInfo = b.descriptionInfo;
        this.descriptionType = b.descriptionType;
        this.sizeChartInfo = b.sizeChartInfo;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long globalItemId;
        private Long categoryId;
        private String globalItemName;
        private String description;
        private String globalItemSku;
        private Float weight;
        private DimensionEntry dimension;
        private PreOrderEntry preOrder;
        private String condition;
        private ImageInfoEntry image;
        private List<String> videoUploadId;
        private BrandEntry brand;
        private List<AttributeEntry> attributeList;
        private DescriptionInfoEntry descriptionInfo;
        private String descriptionType;
        private SizeChartInfoEntry sizeChartInfo;

        public Builder globalItemId(Long globalItemId) {
            this.globalItemId = globalItemId;
            return this;
        }

        public Builder categoryId(Long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        public Builder globalItemName(String globalItemName) {
            this.globalItemName = globalItemName;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder globalItemSku(String globalItemSku) {
            this.globalItemSku = globalItemSku;
            return this;
        }

        public Builder weight(Float weight) {
            this.weight = weight;
            return this;
        }

        public Builder dimension(DimensionEntry dimension) {
            this.dimension = dimension;
            return this;
        }

        public Builder preOrder(PreOrderEntry preOrder) {
            this.preOrder = preOrder;
            return this;
        }

        public Builder condition(String condition) {
            this.condition = condition;
            return this;
        }

        public Builder image(ImageInfoEntry image) {
            this.image = image;
            return this;
        }

        public Builder videoUploadId(List<String> videoUploadId) {
            this.videoUploadId = videoUploadId;
            return this;
        }

        public Builder brand(BrandEntry brand) {
            this.brand = brand;
            return this;
        }

        public Builder attributeList(List<AttributeEntry> attributeList) {
            this.attributeList = attributeList;
            return this;
        }

        public Builder descriptionInfo(DescriptionInfoEntry descriptionInfo) {
            this.descriptionInfo = descriptionInfo;
            return this;
        }

        public Builder descriptionType(String descriptionType) {
            this.descriptionType = descriptionType;
            return this;
        }

        public Builder sizeChartInfo(SizeChartInfoEntry sizeChartInfo) {
            this.sizeChartInfo = sizeChartInfo;
            return this;
        }

        public UpdateGlobalItemRequest build() {
            UpdateGlobalItemRequest request =
                    new UpdateGlobalItemRequest(this);
            request.validate();
            return request;
        }
    }
}
