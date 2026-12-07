package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.add_global_model}: add global
 * models under a global item (1..50 per call).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddGlobalModelRequest {

    /** Maximum number of models per call. */
    public static final int MAX_MODELS = 50;

    /** ID of global item (required). */
    private Long globalItemId;

    /** Global model setting list (required, 1..50). */
    private List<GlobalModelEntry> globalModel;

    private AddGlobalModelRequest(Builder b) {
        this.globalItemId = b.globalItemId;
        this.globalModel = b.globalModel;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("global_item_id", globalItemId);
        m.put("global_model", globalModel);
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

        public Builder globalItemId(Long globalItemId) {
            this.globalItemId = globalItemId;
            return this;
        }

        public Builder globalModel(List<GlobalModelEntry> globalModel) {
            this.globalModel = globalModel;
            return this;
        }

        public AddGlobalModelRequest build() {
            AddGlobalModelRequest request = new AddGlobalModelRequest(this);
            request.validate();
            return request;
        }
    }
}