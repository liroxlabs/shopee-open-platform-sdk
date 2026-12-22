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
 * Request of {@code v2.global_product.get_global_item_info}: get the
 * details of up to 20 global items.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetGlobalItemInfoRequest {

    /** Maximum number of ids per call. */
    public static final int MAX_ITEM_IDS = 20;

    /** Global item id list (required, 1..20). */
    private List<Long> globalItemIdList;

    private GetGlobalItemInfoRequest(List<Long> globalItemIdList) {
        this.globalItemIdList = globalItemIdList;
        validate();
    }

    /** Query parameters of the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("global_item_id_list",
                GetPublishableShopRequest.join(globalItemIdList));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (globalItemIdList == null || globalItemIdList.isEmpty()) {
            throw new IllegalArgumentException(
                    "globalItemIdList is required (1.." + MAX_ITEM_IDS + ")");
        }
        if (globalItemIdList.size() > MAX_ITEM_IDS) {
            throw new IllegalArgumentException(
                    "globalItemIdList accepts at most " + MAX_ITEM_IDS
                            + " ids");
        }
    }
}