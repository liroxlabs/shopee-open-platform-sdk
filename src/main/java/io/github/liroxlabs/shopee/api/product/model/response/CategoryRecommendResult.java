package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.category_recommend}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CategoryRecommendResult {

    /** Recommended category ids. */
    private List<Long> categoryId;
}