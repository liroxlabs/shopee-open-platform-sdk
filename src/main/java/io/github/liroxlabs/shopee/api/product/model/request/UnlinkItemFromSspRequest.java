package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * Request of {@code v2.product.unlink_item_from_ssp}
 * ({@code POST /api/v2/product/unlink_item_from_ssp}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UnlinkItemFromSspRequest {

    private Long itemId;

    /** Non-empty mappings between item models and CSSPs. */
    private List<ModelCsspPairEntry> modelCsspPairs;

    private UnlinkItemFromSspRequest(Long itemId, List<ModelCsspPairEntry> modelCsspPairs) {
        this.itemId = itemId;
        this.modelCsspPairs = modelCsspPairs == null
                ? null : new ArrayList<ModelCsspPairEntry>(modelCsspPairs);
        validate();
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
}