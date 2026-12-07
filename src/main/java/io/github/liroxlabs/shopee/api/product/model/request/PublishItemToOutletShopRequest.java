package io.github.liroxlabs.shopee.api.product.model.request;

import io.github.liroxlabs.shopee.api.product.model.request.BatchPublishItemToOutletShopRequest.OutletPublishItemEntry;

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
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PublishItemToOutletShopRequest {

    private Long martItemId;

    private Long outletShopId;

    private OutletPublishItemEntry publishItem;

    private PublishItemToOutletShopRequest(Builder b) {
        this.martItemId = b.martItemId;
        this.outletShopId = b.outletShopId;
        this.publishItem = b.publishItem;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private Long martItemId;
        private Long outletShopId;
        private OutletPublishItemEntry publishItem;

        /** Required: item ID in the Mart shop. */
        public Builder martItemId(long martItemId) {
            this.martItemId = martItemId;
            return this;
        }

        /** Required: shop ID of the Outlet shop. */
        public Builder outletShopId(long outletShopId) {
            this.outletShopId = outletShopId;
            return this;
        }

        /** Required: the outlet item data to publish. */
        public Builder publishItem(OutletPublishItemEntry publishItem) {
            this.publishItem = publishItem;
            return this;
        }

        public PublishItemToOutletShopRequest build() {
            PublishItemToOutletShopRequest request = new PublishItemToOutletShopRequest(this);
            request.validate();
            return request;
        }
    }
}