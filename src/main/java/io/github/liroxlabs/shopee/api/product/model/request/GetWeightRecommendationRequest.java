package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.product.get_weight_recommendation}
 * ({@code POST /api/v2/product/get_weight_recommendation}).
 *
 * <p>{@code description} is required when {@code descriptionType} is
 * {@code normal}; {@code descriptionInfo} when it is {@code extended}.
 */
@Builder(builderClassName = "Builder")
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

    private GetWeightRecommendationRequest(
            final String itemName,
            final String coverImageId,
            final long categoryId,
            final List<WeightAttributeEntry> attributeList,
            final long brandId,
            final String descriptionType,
            final String description,
            final WeightDescriptionInfo descriptionInfo) {
        this.itemName = itemName;
        this.coverImageId = coverImageId;
        this.categoryId = categoryId;
        this.attributeList = attributeList;
        this.brandId = brandId;
        this.descriptionType = descriptionType;
        this.description = description;
        this.descriptionInfo = descriptionInfo;
        validate();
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
}