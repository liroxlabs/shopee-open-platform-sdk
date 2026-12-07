package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.product.search_unpackaged_model_list}
 * ({@code POST /api/v2/product/search_unpackaged_model_list}).
 *
 * <p>The doc tree marks every field required, but the doc's own sample
 * submits only {@code page_size} + {@code item_name}; all filters except
 * {@code page_size} are therefore treated as optional.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SearchUnpackagedModelListRequest {

    private Integer pageSize;

    private String cursor;

    private Long itemId;

    private String itemName;

    private Long modelId;

    private String unpackagedSkuId;

    private SearchUnpackagedModelListRequest(Builder b) {
        this.pageSize = b.pageSize;
        this.cursor = b.cursor == null ? "" : b.cursor;
        this.itemId = b.itemId;
        this.itemName = b.itemName;
        this.modelId = b.modelId;
        this.unpackagedSkuId = b.unpackagedSkuId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request (null filters omitted). */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (pageSize == null || pageSize < 1 || pageSize > 100) {
            throw new IllegalArgumentException("pageSize must be between 1 and 100");
        }
    }

    public static final class Builder {

        private Integer pageSize;
        private String cursor;
        private Long itemId;
        private String itemName;
        private Long modelId;
        private String unpackagedSkuId;

        /** Required: page size. */
        public Builder pageSize(int pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /** Optional: pagination cursor. */
        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        /** Optional: item id filter. */
        public Builder itemId(long itemId) {
            this.itemId = itemId;
            return this;
        }

        /** Optional: item name keyword filter. */
        public Builder itemName(String itemName) {
            this.itemName = itemName;
            return this;
        }

        /** Optional: model id filter. */
        public Builder modelId(long modelId) {
            this.modelId = modelId;
            return this;
        }

        /** Optional: unpackaged sku id filter. */
        public Builder unpackagedSkuId(String unpackagedSkuId) {
            this.unpackagedSkuId = unpackagedSkuId;
            return this;
        }

        public SearchUnpackagedModelListRequest build() {
            SearchUnpackagedModelListRequest request = new SearchUnpackagedModelListRequest(this);
            request.validate();
            return request;
        }
    }
}