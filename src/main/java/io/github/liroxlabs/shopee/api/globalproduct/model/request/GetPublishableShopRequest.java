package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.get_publishable_shop}: list the
 * shops a global item can be published to. When {@code shopIdList} is
 * omitted, the first 300 publishable shops are returned.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPublishableShopRequest {

    /** Id of global item (required). */
    private Long globalItemId;

    /** Shop id list to check. */
    private List<Long> shopIdList;

    private GetPublishableShopRequest(Builder b) {
        this.globalItemId = b.globalItemId;
        this.shopIdList = b.shopIdList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters of the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("global_item_id", String.valueOf(globalItemId));
        if (shopIdList != null && !shopIdList.isEmpty()) {
            m.put("shop_id_list", join(shopIdList));
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (globalItemId == null) {
            throw new IllegalArgumentException("globalItemId is required");
        }
    }

    static String join(List<Long> ids) {
        StringBuilder sb = new StringBuilder();
        for (Long id : ids) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(id);
        }
        return sb.toString();
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long globalItemId;
        private List<Long> shopIdList;

        public Builder globalItemId(Long globalItemId) {
            this.globalItemId = globalItemId;
            return this;
        }

        public Builder shopIdList(List<Long> shopIdList) {
            this.shopIdList = shopIdList;
            return this;
        }

        public GetPublishableShopRequest build() {
            GetPublishableShopRequest request =
                    new GetPublishableShopRequest(this);
            request.validate();
            return request;
        }
    }
}