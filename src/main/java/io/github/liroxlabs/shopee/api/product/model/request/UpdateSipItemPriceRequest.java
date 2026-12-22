package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.product.update_sip_item_price}
 * ({@code POST /api/v2/product/update_sip_item_price}).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class UpdateSipItemPriceRequest {

    private final long itemId;
    private final List<SipItemPriceEntry> sipItemPrice;

    private UpdateSipItemPriceRequest(final long itemId, final List<SipItemPriceEntry> sipItemPrice) {
        this.itemId = itemId;
        this.sipItemPrice = sipItemPrice;
        validate();
    }

    /** The request as its JSON payload (null fields are omitted by the mapper). */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (itemId <= 0) {
            throw new IllegalArgumentException("itemId is required");
        }
        if (sipItemPrice == null || sipItemPrice.isEmpty()) {
            throw new IllegalArgumentException("sipItemPrice must not be empty");
        }
        for (SipItemPriceEntry entry : sipItemPrice) {
            if (entry == null) {
                throw new IllegalArgumentException("sipItemPrice must not contain null entries");
            }
            entry.validate();
        }
    }
}