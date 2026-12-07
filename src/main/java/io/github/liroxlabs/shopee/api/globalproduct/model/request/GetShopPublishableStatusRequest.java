package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.get_shop_publishable_status}: page
 * through the shops and their publishable status for a global item
 * (page size max 100).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopPublishableStatusRequest {

    /** Maximum page size per call. */
    public static final int MAX_PAGE_SIZE = 100;

    /** Id of global item (required). */
    private Long globalItemId;

    /** Starting entry of the page (default 0). */
    private Integer offset;

    /** Page size (max 100). */
    private Integer pageSize;

    private GetShopPublishableStatusRequest(Builder b) {
        this.globalItemId = b.globalItemId;
        this.offset = b.offset;
        this.pageSize = b.pageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters of the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("global_item_id", String.valueOf(globalItemId));
        if (offset != null) {
            m.put("offset", String.valueOf(offset));
        }
        if (pageSize != null) {
            m.put("page_size", String.valueOf(pageSize));
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (globalItemId == null) {
            throw new IllegalArgumentException("globalItemId is required");
        }
        if (offset != null && offset < 0) {
            throw new IllegalArgumentException("offset must be >= 0");
        }
        if (pageSize != null && pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "pageSize must be at most " + MAX_PAGE_SIZE);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long globalItemId;
        private Integer offset;
        private Integer pageSize;

        public Builder globalItemId(Long globalItemId) {
            this.globalItemId = globalItemId;
            return this;
        }

        public Builder offset(Integer offset) {
            this.offset = offset;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public GetShopPublishableStatusRequest build() {
            GetShopPublishableStatusRequest request =
                    new GetShopPublishableStatusRequest(this);
            request.validate();
            return request;
        }
    }
}