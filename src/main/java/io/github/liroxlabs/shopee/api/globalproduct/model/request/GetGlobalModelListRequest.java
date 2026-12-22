package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.global_product.get_global_model_list}: get the
 * tier variations and global models of a global item.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetGlobalModelListRequest {

    /** The id of global item (required). */
    private Long globalItemId;

    private GetGlobalModelListRequest(Long globalItemId) {
        this.globalItemId = globalItemId;
        validate();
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
}