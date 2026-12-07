package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.init_tier_variation}: initialize
 * the tier variations and models of a global item.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class InitTierVariationRequest {

    /** Maximum number of models per call. */
    public static final int MAX_MODELS = 50;

    /** ID of global item (required). */
    private Long globalItemId;

    /** Model info list (required, at most 50). */
    private List<GlobalModelEntry> globalModel;

    /** Standardise tier variation list. */
    private List<StandardiseTierVariationEntry> standardiseTierVariation;

    private InitTierVariationRequest(Builder b) {
        this.globalItemId = b.globalItemId;
        this.globalModel = b.globalModel;
        this.standardiseTierVariation = b.standardiseTierVariation;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("global_item_id", globalItemId);
        m.put("global_model", globalModel);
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
        if (globalModel == null || globalModel.isEmpty()) {
            throw new IllegalArgumentException(
                    "globalModel is required (1.." + MAX_MODELS + ")");
        }
        if (globalModel.size() > MAX_MODELS) {
            throw new IllegalArgumentException(
                    "globalModel accepts at most " + MAX_MODELS + " entries");
        }
        for (GlobalModelEntry e : globalModel) {
            if (e == null
                    || e.getGlobalModelSku() == null
                    || e.getGlobalModelSku().trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "each globalModel entry needs a globalModelSku");
            }
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long globalItemId;
        private List<GlobalModelEntry> globalModel;
        private List<StandardiseTierVariationEntry> standardiseTierVariation;

        public Builder globalItemId(Long globalItemId) {
            this.globalItemId = globalItemId;
            return this;
        }

        public Builder globalModel(List<GlobalModelEntry> globalModel) {
            this.globalModel = globalModel;
            return this;
        }

        public Builder standardiseTierVariation(
                List<StandardiseTierVariationEntry> standardiseTierVariation) {
            this.standardiseTierVariation = standardiseTierVariation;
            return this;
        }

        public InitTierVariationRequest build() {
            InitTierVariationRequest request =
                    new InitTierVariationRequest(this);
            request.validate();
            return request;
        }
    }
}