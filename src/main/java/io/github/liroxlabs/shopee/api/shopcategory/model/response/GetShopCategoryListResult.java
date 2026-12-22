package io.github.liroxlabs.shopee.api.shopcategory.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.shop_category.get_shop_category_list}
 * ({@code GET /api/v2/shop_category/get_shop_category_list}).
 *
 * <p>Wire key: {@code shop_categorys} (the doc spelling).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopCategoryListResult {

    /** The in-shop categories. */
    private List<ShopCategoryEntry> shopCategorys;

    /** The whole number of in-shop categories under the shop. */
    private Integer totalCount;

    /** Whether the list is more than one page. */
    private Boolean more;

    /** One in-shop category. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ShopCategoryEntry {

        private Long shopCategoryId;

        /** 1 = NORMAL, 2 = INACTIVE, 0 = DELETED. */
        private Integer status;

        /** ShopCategory's name. */
        private String name;

        /** ShopCategory's sort weight (may be negative for system categories). */
        private Integer sortWeight;

        /** The creator of the category (doc sample). */
        private String createdBy;
    }
}