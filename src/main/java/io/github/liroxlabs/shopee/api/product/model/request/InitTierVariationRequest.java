package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.product.init_tier_variation}
 * ({@code POST /api/v2/product/init_tier_variation}).
 *
 * <p>Initialises (one or two) tier variations of an item. The official
 * sample submits {@code tier_variation} and
 * {@code standardise_tier_variation} together; at least one of them is
 * needed - both are optional fields here and validated loosely (samples-win).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class InitTierVariationRequest {

    private final long itemId;
    private final List<AddModelEntry> model;
    private final List<TierVariationEntry> tierVariation;
    private final List<StandardiseTierVariationEntry> standardiseTierVariation;

    private InitTierVariationRequest(
            final long itemId,
            final List<AddModelEntry> model,
            final List<TierVariationEntry> tierVariation,
            final List<StandardiseTierVariationEntry> standardiseTierVariation) {
        this.itemId = itemId;
        this.model = model;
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
        if (model == null || model.isEmpty() || model.size() > 50) {
            throw new IllegalArgumentException("model length must be between 1 and 50");
        }
        for (AddModelEntry entry : model) {
            if (entry == null) {
                throw new IllegalArgumentException("model must not contain null entries");
            }
            entry.validate();
        }
        if (tierVariation == null && standardiseTierVariation == null) {
            throw new IllegalArgumentException(
                    "at least one of tierVariation / standardiseTierVariation is required");
        }
    }
}