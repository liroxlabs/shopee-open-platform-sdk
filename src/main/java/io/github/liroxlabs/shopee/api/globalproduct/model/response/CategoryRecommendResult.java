package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.global_product.category_recommend}: recommended
 * category ids for an item.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CategoryRecommendResult {

    /** Recommended category ids. */
    private List<Integer> categoryId;
}