package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.globalproduct.model.common.PreOrderEntry;

/**
 * Request of {@code v2.global_product.update_global_model}: update the
 * sku settings of existing global models (1..50 per call).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateGlobalModelRequest {

    /** Maximum number of models per call. */
    public static final int MAX_MODELS = 50;

    /** ID of global item (required). */
    private Long globalItemId;

    /** Sku settings for global model (required, 1..50). */
    private List<UpdateGlobalModelEntry> globalModel;

    private UpdateGlobalModelRequest(Builder b) {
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
        for (UpdateGlobalModelEntry e : globalModel) {
            if (e == null || e.getGlobalModelId() == null) {
                throw new IllegalArgumentException(
                        "each globalModel entry needs a globalModelId");
            }
        }
    }

    /** One global model sku setting. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class UpdateGlobalModelEntry {

        /** Sku of global model. */
        private String globalModelSku;

        /** ID of global model (required). */
        private Long globalModelId;

        /** Weight of this global model in KG. */
        private Float weight;

        /** Dimension of this global model. */
        private DimensionEntry dimension;

        /** Pre-order information of this global model. */
        private PreOrderEntry preOrder;

        public UpdateGlobalModelEntry() {
        }

        public UpdateGlobalModelEntry(String globalModelSku,
                                      Long globalModelId) {
            this.globalModelSku = globalModelSku;
            this.globalModelId = globalModelId;
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long globalItemId;
        private List<UpdateGlobalModelEntry> globalModel;

        public Builder globalItemId(Long globalItemId) {
            this.globalItemId = globalItemId;
            return this;
        }

        public Builder globalModel(List<UpdateGlobalModelEntry> globalModel) {
            this.globalModel = globalModel;
            return this;
        }

        public UpdateGlobalModelRequest build() {
            UpdateGlobalModelRequest request =
                    new UpdateGlobalModelRequest(this);
            request.validate();
            return request;
        }
    }
}
