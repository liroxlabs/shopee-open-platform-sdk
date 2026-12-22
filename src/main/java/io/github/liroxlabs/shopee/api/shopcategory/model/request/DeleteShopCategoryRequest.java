package io.github.liroxlabs.shopee.api.shopcategory.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.shop_category.delete_shop_category}
 * ({@code POST /api/v2/shop_category/delete_shop_category}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteShopCategoryRequest {

    private Long shopCategoryId;

    private DeleteShopCategoryRequest(Long shopCategoryId) {
        this.shopCategoryId = shopCategoryId;
        validate();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("shop_category_id", shopCategoryId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (shopCategoryId == null || shopCategoryId < 1L) {
            throw new IllegalArgumentException("shopCategoryId is required");
        }
    }
}