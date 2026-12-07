package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.init_tier_variation}
 * ({@code POST /api/v2/product/init_tier_variation}).
 *
 * <p>Initialises (one or two) tier variations of an item. The official
 * sample submits {@code tier_variation} and
 * {@code standardise_tier_variation} together; at least one of them is
 * needed - both are optional fields here and validated loosely (samples-win).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class InitTierVariationRequest {

    private final long itemId;
    private final List<AddModelEntry> model;
    private final List<TierVariationEntry> tierVariation;
    private final List<StandardiseTierVariationEntry> standardiseTierVariation;

    private InitTierVariationRequest(Builder b) {
        this.itemId = b.itemId;
        this.model = b.model;
        this.tierVariation = b.tierVariation;
        this.standardiseTierVariation = b.standardiseTierVariation;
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

    public static final class Builder {

        private long itemId;
        private List<AddModelEntry> model;
        private List<TierVariationEntry> tierVariation;
        private List<StandardiseTierVariationEntry> standardiseTierVariation;

        /** Required: id of the item. */
        public Builder itemId(long itemId) {
            this.itemId = itemId;
            return this;
        }

        /** Required: 1-50 models of the item. */
        public Builder model(List<AddModelEntry> model) {
            this.model = model;
            return this;
        }

        /** Tier variation config. */
        public Builder tierVariation(List<TierVariationEntry> tierVariation) {
            this.tierVariation = tierVariation;
            return this;
        }

        /** Standardised tier variation config. */
        public Builder standardiseTierVariation(
                List<StandardiseTierVariationEntry> standardiseTierVariation) {
            this.standardiseTierVariation = standardiseTierVariation;
            return this;
        }

        public InitTierVariationRequest build() {
            InitTierVariationRequest request = new InitTierVariationRequest(this);
            request.validate();
            return request;
        }
    }
}