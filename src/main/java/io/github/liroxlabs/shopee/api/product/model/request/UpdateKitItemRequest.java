package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.update_kit_item}
 * ({@code POST /api/v2/product/update_kit_item}).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class UpdateKitItemRequest {

    private final long itemId;
    private final KitItemSetting itemSetting;
    private final KitSyncSetting syncSetting;

    private UpdateKitItemRequest(
            final long itemId,
            final KitItemSetting itemSetting,
            final KitSyncSetting syncSetting) {
        this.itemId = itemId;
        this.itemSetting = itemSetting;
        this.syncSetting = syncSetting;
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
        if (itemSetting == null) {
            throw new IllegalArgumentException("itemSetting is required");
        }
        itemSetting.validate(true);
    }
}