package io.github.liroxlabs.shopee.api.shopcategory.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.shop_category.update_shop_category}
 * ({@code POST /api/v2/shop_category/update_shop_category}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateShopCategoryRequest {

    private Long shopCategoryId;

    /** ShopCategory's name. */
    private String name;

    /** ShopCategory's sort weight. */
    private Integer sortWeight;

    /** NORMAL / INACTIVE / DELETED. */
    private String status;

    private UpdateShopCategoryRequest(Long shopCategoryId, String name, Integer sortWeight, String status) {
        this.shopCategoryId = shopCategoryId;
        this.name = name;
        this.sortWeight = sortWeight;
        this.status = status;
        validate();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("shop_category_id", shopCategoryId);
        m.put("name", name);
        m.put("sort_weight", sortWeight);
        m.put("status", status);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (shopCategoryId == null || shopCategoryId < 1L) {
            throw new IllegalArgumentException("shopCategoryId is required");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name is required");
        }
        if (sortWeight == null) {
            throw new IllegalArgumentException("sortWeight is required");
        }
        if (status == null
                || !status.matches("NORMAL|INACTIVE|DELETED")) {
            throw new IllegalArgumentException(
                    "status is required (NORMAL/INACTIVE/DELETED)");
        }
    }
}