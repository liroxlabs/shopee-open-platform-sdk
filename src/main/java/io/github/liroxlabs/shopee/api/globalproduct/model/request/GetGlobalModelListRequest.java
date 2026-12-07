package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.get_global_model_list}: get the
 * tier variations and global models of a global item.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetGlobalModelListRequest {

    /** The id of global item (required). */
    private Long globalItemId;

    private GetGlobalModelListRequest(Builder b) {
        this.globalItemId = b.globalItemId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters of the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("global_item_id", String.valueOf(globalItemId));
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

        public GetGlobalModelListRequest build() {
            GetGlobalModelListRequest request =
                    new GetGlobalModelListRequest(this);
            request.validate();
            return request;
        }
    }
}