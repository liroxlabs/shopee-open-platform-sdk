package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_item_tenure_info}
 * ({@code POST /api/v2/product/get_item_tenure_info}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemTenureInfoRequest {

    /**
     * Item id. Leave 0 (default) to only get the shop tenure info.
     */
    private Long itemId;

    private GetItemTenureInfoRequest(Long itemId) {
        this.itemId = itemId == null ? 0L : itemId;
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (itemId < 0) {
            throw new IllegalArgumentException("itemId must not be negative");
        }
    }
}