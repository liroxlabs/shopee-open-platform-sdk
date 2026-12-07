package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.boost_item}
 * ({@code POST /api/v2/product/boost_item}).
 *
 * <p>Shopee limits enforced by {@link #validate()}: {@code item_id_list}
 * length 1-5.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class BoostItemRequest {

    private final List<Long> itemIdList;

    private BoostItemRequest(Builder b) {
        this.itemIdList = b.itemIdList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** The request as its JSON payload (null fields are omitted by the mapper). */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (itemIdList == null || itemIdList.isEmpty() || itemIdList.size() > 5) {
            throw new IllegalArgumentException("itemIdList length must be between 1 and 5");
        }
        for (Long id : itemIdList) {
            if (id == null || id <= 0) {
                throw new IllegalArgumentException("itemIdList entries must be positive");
            }
        }
    }

    public static final class Builder {

        private List<Long> itemIdList;

        /** Required: 1-5 items to boost. */
        public Builder itemIdList(List<Long> itemIdList) {
            this.itemIdList = itemIdList;
            return this;
        }

        public Builder itemIdList(Long... itemIdList) {
            return itemIdList(itemIdList == null ? null : java.util.Arrays.asList(itemIdList));
        }

        public BoostItemRequest build() {
            BoostItemRequest request = new BoostItemRequest(this);
            request.validate();
            return request;
        }
    }
}