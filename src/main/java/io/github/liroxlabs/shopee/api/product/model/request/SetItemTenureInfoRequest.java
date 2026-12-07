package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.product.set_item_tenure_info}
 * ({@code POST /api/v2/product/set_item_tenure_info}).
 */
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

    private SetItemTenureInfoRequest(Builder b) {
        this.itemId = b.itemId;
        this.tenureKey = b.tenureKey;
        this.optOut = b.optOut;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private Long itemId;
        private Integer tenureKey;
        private Boolean optOut;

        /** Required: id of the item to change. */
        public Builder itemId(long itemId) {
            this.itemId = itemId;
            return this;
        }

        /** Optional: new sspl tenure (months). */
        public Builder tenureKey(int tenureKey) {
            this.tenureKey = tenureKey;
            return this;
        }

        /** Optional: opt out of sspl tenure. */
        public Builder optOut(boolean optOut) {
            this.optOut = optOut;
            return this;
        }

        public SetItemTenureInfoRequest build() {
            SetItemTenureInfoRequest request = new SetItemTenureInfoRequest(this);
            request.validate();
            return request;
        }
    }
}