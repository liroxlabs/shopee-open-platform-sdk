package io.github.liroxlabs.shopee.api.shopcategory.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.shop_category.get_item_list}
 * ({@code GET /api/v2/shop_category/get_item_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemListResult {

    /** Shopee's unique identifiers of the items under the category. */
    private List<Long> itemList;

    /** The whole number of items under the shop category. */
    private Integer totalCount;

    /** Whether the item list is more than one page. */
    private Boolean more;
}