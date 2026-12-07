package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.add_kit_item}
 * ({@code POST /api/v2/product/add_kit_item}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class AddKitItemRequest {

    private final KitItemSetting itemSetting;
    private final KitSyncSetting syncSetting;

    private AddKitItemRequest(Builder b) {
        this.itemSetting = b.itemSetting;
        this.syncSetting = b.syncSetting;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** The request as its JSON payload (null fields are omitted by the mapper). */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (itemSetting == null) {
            throw new IllegalArgumentException("itemSetting is required");
        }
        itemSetting.validate(false);
    }

    public static final class Builder {

        private KitItemSetting itemSetting;
        private KitSyncSetting syncSetting;

        /** Required: the item setting of the kit item. */
        public Builder itemSetting(KitItemSetting itemSetting) {
            this.itemSetting = itemSetting;
            return this;
        }

        /** Optional: auto sync DTS from the main component. */
        public Builder syncSetting(KitSyncSetting syncSetting) {
            this.syncSetting = syncSetting;
            return this;
        }

        public AddKitItemRequest build() {
            AddKitItemRequest request = new AddKitItemRequest(this);
            request.validate();
            return request;
        }
    }
}