package io.github.liroxlabs.shopee.api.shopcategory.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.shop_category.add_shop_category}
 * ({@code POST /api/v2/shop_category/add_shop_category}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddShopCategoryResult {

    /** ShopCategory's unique identifier. */
    private Long shopCategoryId;
}