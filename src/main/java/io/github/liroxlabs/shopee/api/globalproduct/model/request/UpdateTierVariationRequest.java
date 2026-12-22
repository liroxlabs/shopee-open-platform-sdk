package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.global_product.update_tier_variation}: update
 * the tier variation assignment of existing models.
 */
@Builder(builderClassName = "Builder")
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

    private UpdateTierVariationRequest(
            Long globalItemId,
            List<ModelTierEntry> modelList,
            List<StandardiseTierVariationEntry> standardiseTierVariation) {
        this.globalItemId = globalItemId;
        this.modelList = modelList;
        this.standardiseTierVariation = standardiseTierVariation;
        validate();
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
}