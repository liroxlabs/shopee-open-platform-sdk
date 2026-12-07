package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.update_sip_item_price}
 * ({@code POST /api/v2/product/update_sip_item_price}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class UpdateSipItemPriceRequest {

    private final long itemId;
    private final List<SipItemPriceEntry> sipItemPrice;

    private UpdateSipItemPriceRequest(Builder b) {
        this.itemId = b.itemId;
        this.sipItemPrice = b.sipItemPrice;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private long itemId;
        private List<SipItemPriceEntry> sipItemPrice;

        /** Required: id of the item. */
        public Builder itemId(long itemId) {
            this.itemId = itemId;
            return this;
        }

        /** Required: the models with their new SIP prices. */
        public Builder sipItemPrice(List<SipItemPriceEntry> sipItemPrice) {
            this.sipItemPrice = sipItemPrice;
            return this;
        }

        public UpdateSipItemPriceRequest build() {
            UpdateSipItemPriceRequest request = new UpdateSipItemPriceRequest(this);
            request.validate();
            return request;
        }
    }
}