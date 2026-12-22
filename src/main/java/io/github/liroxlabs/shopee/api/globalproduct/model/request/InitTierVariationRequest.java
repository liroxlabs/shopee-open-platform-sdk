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
 * Request of {@code v2.global_product.init_tier_variation}: initialize
 * the tier variations and models of a global item.
 */
@Builder(builderClassName = "Builder")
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

    private InitTierVariationRequest(
            Long globalItemId,
            List<GlobalModelEntry> globalModel,
            List<StandardiseTierVariationEntry> standardiseTierVariation) {
        this.globalItemId = globalItemId;
        this.globalModel = globalModel;
        this.standardiseTierVariation = standardiseTierVariation;
        validate();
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
}