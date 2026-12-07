package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.update_tier_variation}
 * ({@code POST /api/v2/product/update_tier_variation}).
 *
 * <p>Updates the tier variations of an existing item. The official sample
 * submits only {@code item_id} + {@code tier_variation} (no model list, no
 * standardised list) - those two fields are therefore optional
 * (samples-win rule).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class UpdateTierVariationRequest {

    private final long itemId;
    private final List<UpdateTierVariationModelEntry> modelList;
    private final List<TierVariationEntry> tierVariation;
    private final List<StandardiseTierVariationEntry> standardiseTierVariation;

    private UpdateTierVariationRequest(Builder b) {
        this.itemId = b.itemId;
        this.modelList = b.modelList;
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

    public static final class Builder {

        private long itemId;
        private List<UpdateTierVariationModelEntry> modelList;
        private List<TierVariationEntry> tierVariation;
        private List<StandardiseTierVariationEntry> standardiseTierVariation;

        /** Required: id of the item. */
        public Builder itemId(long itemId) {
            this.itemId = itemId;
            return this;
        }

        /** Model list with their new tier index. */
        public Builder modelList(List<UpdateTierVariationModelEntry> modelList) {
            this.modelList = modelList;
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

        public UpdateTierVariationRequest build() {
            UpdateTierVariationRequest request = new UpdateTierVariationRequest(this);
            request.validate();
            return request;
        }
    }
}