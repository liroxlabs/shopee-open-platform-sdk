package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.product.update_tier_variation}
 * ({@code POST /api/v2/product/update_tier_variation}).
 *
 * <p>Updates the tier variations of an existing item. The official sample
 * submits only {@code item_id} + {@code tier_variation} (no model list, no
 * standardised list) - those two fields are therefore optional
 * (samples-win rule).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class UpdateTierVariationRequest {

    private final long itemId;
    private final List<UpdateTierVariationModelEntry> modelList;
    private final List<TierVariationEntry> tierVariation;
    private final List<StandardiseTierVariationEntry> standardiseTierVariation;

    private UpdateTierVariationRequest(
            final long itemId,
            final List<UpdateTierVariationModelEntry> modelList,
            final List<TierVariationEntry> tierVariation,
            final List<StandardiseTierVariationEntry> standardiseTierVariation) {
        this.itemId = itemId;
        this.modelList = modelList;
        this.tierVariation = tierVariation;
        this.standardiseTierVariation = standardiseTierVariation;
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
        if (modelList != null) {
            if (modelList.size() > 50) {
                throw new IllegalArgumentException("modelList length must be <= 50");
            }
            for (UpdateTierVariationModelEntry entry : modelList) {
                if (entry == null) {
                    throw new IllegalArgumentException("modelList must not contain null entries");
                }
                entry.validate();
            }
        }
    }
}