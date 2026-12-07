package io.github.liroxlabs.shopee.api.shopcategory.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.shop_category.update_shop_category}
 * ({@code POST /api/v2/shop_category/update_shop_category}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateShopCategoryResult {

    private Long shopCategoryId;

    /** ShopCategory's name. */
    private String name;

    /** ShopCategory's sort weight. */
    private Integer sortWeight;

    /** NORMAL / INACTIVE / DELETED. */
    private String status;
}