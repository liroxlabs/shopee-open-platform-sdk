package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.get_published_list}: list the
 * items a global item has been published to. When {@code shopIdList}
 * is omitted, the first 300 published shops are returned.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPublishedListRequest {

    /** Id of global item (required). */
    private Long globalItemId;

    /** Shop id list to check. */
    private List<Long> shopIdList;

    private GetPublishedListRequest(Builder b) {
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

        public GetPublishedListRequest build() {
            GetPublishedListRequest request =
                    new GetPublishedListRequest(this);
            request.validate();
            return request;
        }
    }
}