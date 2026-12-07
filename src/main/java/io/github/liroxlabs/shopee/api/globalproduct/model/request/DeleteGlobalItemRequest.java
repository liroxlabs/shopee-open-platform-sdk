package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.delete_global_item}: delete a
 * global item.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteGlobalItemRequest {

    /** The id of global item to delete (required). */
    private Long globalItemId;

    private DeleteGlobalItemRequest(Builder b) {
        this.globalItemId = b.globalItemId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("global_item_id", globalItemId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (globalItemId == null) {
            throw new IllegalArgumentException("globalItemId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long globalItemId;

        public Builder globalItemId(Long globalItemId) {
            this.globalItemId = globalItemId;
            return this;
        }

        public DeleteGlobalItemRequest build() {
            DeleteGlobalItemRequest request =
                    new DeleteGlobalItemRequest(this);
            request.validate();
            return request;
        }
    }
}