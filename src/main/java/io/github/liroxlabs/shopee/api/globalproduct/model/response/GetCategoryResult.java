package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.global_product.get_category}: the category tree
 * of the global product catalog.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCategoryResult {

    /** Category list. */
    private List<CategoryEntry> categoryList;

    /** One category. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CategoryEntry {

        /** ID for category. */
        private Integer categoryId;

        /** ID for parent category. */
        private Integer parentCategoryId;

        /** English category name. */
        private String originalCategoryName;

        /** Display category name (depends on the requested language). */
        private String displayCategoryName;

        /** Whether this category has active children. */
        private Boolean hasChildren;

        public CategoryEntry() {
        }
    }
}