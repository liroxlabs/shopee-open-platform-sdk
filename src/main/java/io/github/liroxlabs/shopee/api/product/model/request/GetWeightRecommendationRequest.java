package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_weight_recommendation}
 * ({@code POST /api/v2/product/get_weight_recommendation}).
 *
 * <p>{@code description} is required when {@code descriptionType} is
 * {@code normal}; {@code descriptionInfo} when it is {@code extended}.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetWeightRecommendationRequest {

    private final String itemName;
    private final String coverImageId;
    private final long categoryId;
    private final List<WeightAttributeEntry> attributeList;
    private final long brandId;
    private final String descriptionType;
    private final String description;
    private final WeightDescriptionInfo descriptionInfo;

    private GetWeightRecommendationRequest(Builder b) {
        this.itemName = b.itemName;
        this.coverImageId = b.coverImageId;
        this.categoryId = b.categoryId;
        this.attributeList = b.attributeList;
        this.brandId = b.brandId;
        this.descriptionType = b.descriptionType;
        this.description = b.description;
        this.descriptionInfo = b.descriptionInfo;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** The request as its JSON payload (null fields are omitted by the mapper). */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (itemName == null || itemName.isEmpty()) {
            throw new IllegalArgumentException("itemName is required");
        }
        if (coverImageId == null || coverImageId.isEmpty()) {
            throw new IllegalArgumentException("coverImageId is required");
        }
        if (categoryId <= 0) {
            throw new IllegalArgumentException("categoryId is required");
        }
        if (attributeList == null || attributeList.isEmpty()) {
            throw new IllegalArgumentException("attributeList must not be empty");
        }
        for (WeightAttributeEntry entry : attributeList) {
            if (entry == null) {
                throw new IllegalArgumentException("attributeList must not contain null entries");
            }
            entry.validate();
        }
        if (brandId <= 0) {
            throw new IllegalArgumentException("brandId is required");
        }
        if (!"normal".equals(descriptionType) && !"extended".equals(descriptionType)) {
            throw new IllegalArgumentException("descriptionType must be normal or extended");
        }
        if ("normal".equals(descriptionType) && (description == null || description.isEmpty())) {
            throw new IllegalArgumentException("description is required when descriptionType is normal");
        }
        if ("extended".equals(descriptionType) && descriptionInfo == null) {
            throw new IllegalArgumentException("descriptionInfo is required when descriptionType is extended");
        }
    }

    public static final class Builder {

        private String itemName;
        private String coverImageId;
        private long categoryId;
        private List<WeightAttributeEntry> attributeList;
        private long brandId;
        private String descriptionType;
        private String description;
        private WeightDescriptionInfo descriptionInfo;

        /** Required: item name in local language. */
        public Builder itemName(String itemName) {
            this.itemName = itemName;
            return this;
        }

        /** Required: image id of the first product image. */
        public Builder coverImageId(String coverImageId) {
            this.coverImageId = coverImageId;
            return this;
        }

        /** Required: category id. */
        public Builder categoryId(long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        /** Required: the attributes of the item. */
        public Builder attributeList(List<WeightAttributeEntry> attributeList) {
            this.attributeList = attributeList;
            return this;
        }

        /** Required: brand id. */
        public Builder brandId(long brandId) {
            this.brandId = brandId;
            return this;
        }

        /** Required: {@code normal} or {@code extended}. */
        public Builder descriptionType(String descriptionType) {
            this.descriptionType = descriptionType;
            return this;
        }

        /** Required when descriptionType is normal. */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /** Required when descriptionType is extended. */
        public Builder descriptionInfo(WeightDescriptionInfo descriptionInfo) {
            this.descriptionInfo = descriptionInfo;
            return this;
        }

        public GetWeightRecommendationRequest build() {
            GetWeightRecommendationRequest request = new GetWeightRecommendationRequest(this);
            request.validate();
            return request;
        }
    }
}