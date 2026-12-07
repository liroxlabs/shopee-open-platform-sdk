package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.update_kit_item}
 * ({@code POST /api/v2/product/update_kit_item}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class UpdateKitItemRequest {

    private final long itemId;
    private final KitItemSetting itemSetting;
    private final KitSyncSetting syncSetting;

    private UpdateKitItemRequest(Builder b) {
        this.itemId = b.itemId;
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
        if (itemId <= 0) {
            throw new IllegalArgumentException("itemId is required");
        }
        if (itemSetting == null) {
            throw new IllegalArgumentException("itemSetting is required");
        }
        itemSetting.validate(true);
    }

    public static final class Builder {

        private long itemId;
        private KitItemSetting itemSetting;
        private KitSyncSetting syncSetting;

        /** Required: id of the kit item. */
        public Builder itemId(long itemId) {
            this.itemId = itemId;
            return this;
        }

        /** Required: the item setting of the kit item (model ids required). */
        public Builder itemSetting(KitItemSetting itemSetting) {
            this.itemSetting = itemSetting;
            return this;
        }

        /** Optional: auto sync DTS from the main component. */
        public Builder syncSetting(KitSyncSetting syncSetting) {
            this.syncSetting = syncSetting;
            return this;
        }

        public UpdateKitItemRequest build() {
            UpdateKitItemRequest request = new UpdateKitItemRequest(this);
            request.validate();
            return request;
        }
    }
}