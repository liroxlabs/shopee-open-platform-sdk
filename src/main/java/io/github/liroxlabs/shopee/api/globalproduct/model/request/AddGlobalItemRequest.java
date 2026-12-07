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
 * Request of {@code v2.global_product.add_global_item}: add a global
 * item (MTSKU master). Required per the official spec:
 * {@code category_id}, {@code global_item_name}, {@code description},
 * {@code original_price}, {@code weight}, {@code pre_order} and
 * {@code condition}; everything else is optional.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddGlobalItemRequest {

    /** Allowed {@code description_type} values. */
    public static final List<String> DESCRIPTION_TYPES =
            Arrays.asList("normal", "extended");

    /** Category id of global item (required). */
    private Long categoryId;

    /** Name of global item (required). */
    private String globalItemName;

    /** Description of global item (required). */
    private String description;

    /** Sku of global item. */
    private String globalItemSku;

    /** Image information of global item. */
    private ImageInfoEntry image;

    /** Original price of global item (required). */
    private Float originalPrice;

    /** Normal stock of global item. */
    private Long normalStock;

    /** Weight of global item in KG (required). */
    private Float weight;

    /** Dimension information of global item. */
    private DimensionEntry dimension;

    /** Preorder information of global item (required). */
    private PreOrderEntry preOrder;

    /** Condition of global item, "NEW" or "USED" (required). */
    private String condition;

    /**
     * Video upload ids (at most one).
     */
    private List<String> videoUploadId;

    /** Brand of global item. */
    private BrandEntry brand;

    /** Item attributes. */
    private List<AttributeEntry> attributeList;

    /** New description field (whitelist sellers only). */
    private DescriptionInfoEntry descriptionInfo;

    /** "normal" or "extended". */
    private String descriptionType;

    /** Seller stock of global item. */
    private List<SellerStockEntry> sellerStock;

    /** Category recommendation service id. */
    private String dsCatRcmdId;

    /** Size chart information. */
    private SizeChartInfoEntry sizeChartInfo;

    private AddGlobalItemRequest(Builder b) {
        this.categoryId = b.categoryId;
        this.globalItemName = b.globalItemName;
        this.description = b.description;
        this.globalItemSku = b.globalItemSku;
        this.image = b.image;
        this.originalPrice = b.originalPrice;
        this.normalStock = b.normalStock;
        this.weight = b.weight;
        this.dimension = b.dimension;
        this.preOrder = b.preOrder;
        this.condition = b.condition;
        this.videoUploadId = b.videoUploadId;
        this.brand = b.brand;
        this.attributeList = b.attributeList;
        this.descriptionInfo = b.descriptionInfo;
        this.descriptionType = b.descriptionType;
        this.sellerStock = b.sellerStock;
        this.dsCatRcmdId = b.dsCatRcmdId;
        this.sizeChartInfo = b.sizeChartInfo;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("category_id", categoryId);
        m.put("global_item_name", globalItemName);
        m.put("description", description);
        if (globalItemSku != null) {
            m.put("global_item_sku", globalItemSku);
        }
        if (image != null) {
            m.put("image", image);
        }
        m.put("original_price", originalPrice);
        if (normalStock != null) {
            m.put("normal_stock", normalStock);
        }
        m.put("weight", weight);
        if (dimension != null) {
            m.put("dimension", dimension);
        }
        m.put("pre_order", preOrder);
        m.put("condition", condition);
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
        if (sellerStock != null) {
            m.put("seller_stock", sellerStock);
        }
        if (dsCatRcmdId != null) {
            m.put("ds_cat_rcmd_id", dsCatRcmdId);
        }
        if (sizeChartInfo != null) {
            m.put("size_chart_info", sizeChartInfo);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (categoryId == null) {
            throw new IllegalArgumentException("categoryId is required");
        }
        if (globalItemName == null || globalItemName.trim().isEmpty()) {
            throw new IllegalArgumentException("globalItemName is required");
        }
        if (description == null) {
            throw new IllegalArgumentException("description is required");
        }
        if (originalPrice == null) {
            throw new IllegalArgumentException("originalPrice is required");
        }
        if (weight == null) {
            throw new IllegalArgumentException("weight is required");
        }
        if (preOrder == null || preOrder.getDaysToShip() == null) {
            throw new IllegalArgumentException(
                    "preOrder with daysToShip is required");
        }
        if (condition == null || condition.trim().isEmpty()) {
            throw new IllegalArgumentException("condition is required");
        }
        if (videoUploadId != null && videoUploadId.size() > 1) {
            throw new IllegalArgumentException(
                    "videoUploadId accepts at most one id");
        }
        if (descriptionType != null
                && !DESCRIPTION_TYPES.contains(descriptionType)) {
            throw new IllegalArgumentException(
                    "descriptionType must be one of " + DESCRIPTION_TYPES);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long categoryId;
        private String globalItemName;
        private String description;
        private String globalItemSku;
        private ImageInfoEntry image;
        private Float originalPrice;
        private Long normalStock;
        private Float weight;
        private DimensionEntry dimension;
        private PreOrderEntry preOrder;
        private String condition;
        private List<String> videoUploadId;
        private BrandEntry brand;
        private List<AttributeEntry> attributeList;
        private DescriptionInfoEntry descriptionInfo;
        private String descriptionType;
        private List<SellerStockEntry> sellerStock;
        private String dsCatRcmdId;
        private SizeChartInfoEntry sizeChartInfo;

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

        public Builder image(ImageInfoEntry image) {
            this.image = image;
            return this;
        }

        public Builder originalPrice(Float originalPrice) {
            this.originalPrice = originalPrice;
            return this;
        }

        public Builder normalStock(Long normalStock) {
            this.normalStock = normalStock;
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

        public Builder sellerStock(List<SellerStockEntry> sellerStock) {
            this.sellerStock = sellerStock;
            return this;
        }

        public Builder dsCatRcmdId(String dsCatRcmdId) {
            this.dsCatRcmdId = dsCatRcmdId;
            return this;
        }

        public Builder sizeChartInfo(SizeChartInfoEntry sizeChartInfo) {
            this.sizeChartInfo = sizeChartInfo;
            return this;
        }

        public AddGlobalItemRequest build() {
            AddGlobalItemRequest request = new AddGlobalItemRequest(this);
            request.validate();
            return request;
        }
    }
}
