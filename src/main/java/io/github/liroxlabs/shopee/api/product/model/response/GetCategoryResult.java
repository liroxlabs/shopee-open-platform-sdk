package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.get_category}: the full category tree of the
 * shop's market.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCategoryResult {

    private List<CategoryEntry> categoryList;

    /** One category node. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CategoryEntry {

        /** ID of the category. */
        private Long categoryId;

        /** ID of the parent category. */
        private Long parentCategoryId;

        /** Default name of the category. */
        private String originalCategoryName;

        /** Display name (language dependent). */
        private String displayCategoryName;

        /** Whether the category has active children. */
        private Boolean hasChildren;
    }
}