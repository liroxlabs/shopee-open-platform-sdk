package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One entry of the extended description {@code field_list} of
 * {@code v2.product.get_weight_recommendation}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WeightDescriptionField {

    /** Required: {@code text} or {@code image}. */
    private String fieldType;

    /** Required when field_type is text. */
    private String text;

    /** Required when field_type is image. */
    private WeightDescriptionImage imageInfo;

    /** Image info of an extended description field. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class WeightDescriptionImage {
        /** Required: image id. */
        private String imageId;
    }

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (!"text".equals(fieldType) && !"image".equals(fieldType)) {
            throw new IllegalArgumentException("fieldType must be text or image");
        }
        if ("text".equals(fieldType) && (text == null || text.isEmpty())) {
            throw new IllegalArgumentException("text is required when fieldType is text");
        }
        if ("image".equals(fieldType)) {
            if (imageInfo == null || imageInfo.getImageId() == null || imageInfo.getImageId().isEmpty()) {
                throw new IllegalArgumentException("imageInfo.imageId is required when fieldType is image");
            }
        }
    }
}