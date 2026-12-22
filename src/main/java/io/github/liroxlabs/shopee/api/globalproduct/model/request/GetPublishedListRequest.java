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
 * Request of {@code v2.global_product.get_published_list}: list the
 * items a global item has been published to. When {@code shopIdList}
 * is omitted, the first 300 published shops are returned.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPublishedListRequest {

    /** Id of global item (required). */
    private Long globalItemId;

    /** Shop id list to check. */
    private List<Long> shopIdList;

    private GetPublishedListRequest(Long globalItemId, List<Long> shopIdList) {
        this.globalItemId = globalItemId;
        this.shopIdList = shopIdList;
        validate();
    }

    /** Query parameters of the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("global_item_id", String.valueOf(globalItemId));
        if (shopIdList != null && !shopIdList.isEmpty()) {
            m.put("shop_id_list",
                    GetPublishableShopRequest.join(shopIdList));
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (globalItemId == null) {
            throw new IllegalArgumentException("globalItemId is required");
        }
    }
}