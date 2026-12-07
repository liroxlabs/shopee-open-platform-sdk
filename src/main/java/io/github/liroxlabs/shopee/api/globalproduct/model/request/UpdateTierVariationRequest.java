package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.update_tier_variation}: update
 * the tier variation assignment of existing models.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateTierVariationRequest {

    /** ID of global item (required). */
    private Long globalItemId;

    /** Model tier index updates. */
    private List<ModelTierEntry> modelList;

    /** Standardise tier variation of the item. */
    private List<StandardiseTierVariationEntry> standardiseTierVariation;

    private UpdateTierVariationRequest(Builder b) {
        this.globalItemId = b.globalItemId;
        this.modelList = b.modelList;
        this.standardiseTierVariation = b.standardiseTierVariation;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("global_item_id", globalItemId);
        if (modelList != null) {
            m.put("model_list", modelList);
        }
        if (standardiseTierVariation != null) {
            m.put("standardise_tier_variation", standardiseTierVariation);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (globalItemId == null) {
            throw new IllegalArgumentException("globalItemId is required");
        }
    }

    /** One model tier index update. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ModelTierEntry {

        /** ID of model. */
        private Long modelId;

        /** Model's tier variation index. */
        private Integer tierIndex;

        public ModelTierEntry() {
        }

        public ModelTierEntry(Long modelId, Integer tierIndex) {
            this.modelId = modelId;
            this.tierIndex = tierIndex;
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long globalItemId;
        private List<ModelTierEntry> modelList;
        private List<StandardiseTierVariationEntry> standardiseTierVariation;

        public Builder globalItemId(Long globalItemId) {
            this.globalItemId = globalItemId;
            return this;
        }

        public Builder modelList(List<ModelTierEntry> modelList) {
            this.modelList = modelList;
            return this;
        }

        public Builder standardiseTierVariation(
                List<StandardiseTierVariationEntry> standardiseTierVariation) {
            this.standardiseTierVariation = standardiseTierVariation;
            return this;
        }

        public UpdateTierVariationRequest build() {
            UpdateTierVariationRequest request =
                    new UpdateTierVariationRequest(this);
            request.validate();
            return request;
        }
    }
}