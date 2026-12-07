package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.delete_global_model}: delete one
 * global model of a global item.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteGlobalModelRequest {

    /** Shopee's unique identifier for an global item (required). */
    private Long globalItemId;

    /** Shopee's unique identifier for an global model (required). */
    private Long globalModelId;

    private DeleteGlobalModelRequest(Builder b) {
        this.globalItemId = b.globalItemId;
        this.globalModelId = b.globalModelId;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long globalItemId;
        private Long globalModelId;

        public Builder globalItemId(Long globalItemId) {
            this.globalItemId = globalItemId;
            return this;
        }

        public Builder globalModelId(Long globalModelId) {
            this.globalModelId = globalModelId;
            return this;
        }

        public DeleteGlobalModelRequest build() {
            DeleteGlobalModelRequest request =
                    new DeleteGlobalModelRequest(this);
            request.validate();
            return request;
        }
    }
}