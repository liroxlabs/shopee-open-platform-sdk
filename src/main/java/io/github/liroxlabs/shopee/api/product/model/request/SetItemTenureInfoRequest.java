package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.product.set_item_tenure_info}
 * ({@code POST /api/v2/product/set_item_tenure_info}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SetItemTenureInfoRequest {

    private Long itemId;

    /** Optional: new sspl tenure; omit to keep the current one. */
    private Integer tenureKey;

    /** Optional: opt the item out of sspl tenure (doc sample). */
    private Boolean optOut;

    private SetItemTenureInfoRequest(Long itemId, Integer tenureKey, Boolean optOut) {
        this.itemId = itemId;
        this.tenureKey = tenureKey;
        this.optOut = optOut;
        validate();
    }

    /** JSON payload of the request (null fields omitted). */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (itemId == null) {
            throw new IllegalArgumentException("itemId is required");
        }
        if (tenureKey != null && tenureKey <= 0) {
            throw new IllegalArgumentException("tenureKey must be positive when set");
        }
    }
}