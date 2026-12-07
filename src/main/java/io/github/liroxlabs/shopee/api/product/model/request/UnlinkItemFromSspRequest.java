package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.ArrayList;
import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.product.unlink_item_from_ssp}
 * ({@code POST /api/v2/product/unlink_item_from_ssp}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UnlinkItemFromSspRequest {

    private Long itemId;

    /** Non-empty mappings between item models and CSSPs. */
    private List<ModelCsspPairEntry> modelCsspPairs;

    private UnlinkItemFromSspRequest(Builder b) {
        this.itemId = b.itemId;
        this.modelCsspPairs = b.modelCsspPairs == null
                ? null : new ArrayList<ModelCsspPairEntry>(b.modelCsspPairs);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (itemId == null) {
            throw new IllegalArgumentException("itemId is required");
        }
        if (modelCsspPairs == null || modelCsspPairs.isEmpty()) {
            throw new IllegalArgumentException("modelCsspPairs must not be empty");
        }
        for (ModelCsspPairEntry pair : modelCsspPairs) {
            if (pair == null) {
                throw new IllegalArgumentException(
                        "modelCsspPairs must not contain null entries");
            }
            pair.validate();
        }
    }

    public static final class Builder {

        private Long itemId;
        private List<ModelCsspPairEntry> modelCsspPairs;

        /** Required: id of the item. */
        public Builder itemId(long itemId) {
            this.itemId = itemId;
            return this;
        }

        /** Required: model/CSSP mappings, non-empty. */
        public Builder modelCsspPairs(List<ModelCsspPairEntry> modelCsspPairs) {
            this.modelCsspPairs = modelCsspPairs;
            return this;
        }

        public UnlinkItemFromSspRequest build() {
            UnlinkItemFromSspRequest request = new UnlinkItemFromSspRequest(this);
            request.validate();
            return request;
        }
    }
}