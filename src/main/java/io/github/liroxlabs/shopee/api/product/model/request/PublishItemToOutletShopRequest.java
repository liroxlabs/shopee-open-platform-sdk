package io.github.liroxlabs.shopee.api.product.model.request;

import io.github.liroxlabs.shopee.api.product.model.request.BatchPublishItemToOutletShopRequest.OutletPublishItemEntry;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.product.publish_item_to_outlet_shop}
 * ({@code POST /api/v2/product/publish_item_to_outlet_shop}).
 *
 * <p>Note: this endpoint has no published detail page on the open platform
 * (doc fetch returns error_not_exists); it is modelled on the batch
 * variant {@code batch_publish_item_to_outlet_shop} with a single item.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PublishItemToOutletShopRequest {

    private Long martItemId;

    private Long outletShopId;

    private OutletPublishItemEntry publishItem;

    private PublishItemToOutletShopRequest(
            Long martItemId,
            Long outletShopId,
            OutletPublishItemEntry publishItem) {
        this.martItemId = martItemId;
        this.outletShopId = outletShopId;
        this.publishItem = publishItem;
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (martItemId == null) {
            throw new IllegalArgumentException("martItemId is required");
        }
        if (outletShopId == null) {
            throw new IllegalArgumentException("outletShopId is required");
        }
        if (publishItem == null) {
            throw new IllegalArgumentException("publishItem is required");
        }
        publishItem.validate();
    }
}