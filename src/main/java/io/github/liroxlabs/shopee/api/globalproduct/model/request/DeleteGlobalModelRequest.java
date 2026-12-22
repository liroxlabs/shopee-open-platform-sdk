package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.global_product.delete_global_model}: delete one
 * global model of a global item.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteGlobalModelRequest {

    /** Shopee's unique identifier for an global item (required). */
    private Long globalItemId;

    /** Shopee's unique identifier for an global model (required). */
    private Long globalModelId;

    private DeleteGlobalModelRequest(Long globalItemId, Long globalModelId) {
        this.globalItemId = globalItemId;
        this.globalModelId = globalModelId;
        validate();
    }

    /** JSON payload of the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("global_item_id", globalItemId);
        m.put("global_model_id", globalModelId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (globalItemId == null) {
            throw new IllegalArgumentException("globalItemId is required");
        }
        if (globalModelId == null) {
            throw new IllegalArgumentException("globalModelId is required");
        }
    }
}