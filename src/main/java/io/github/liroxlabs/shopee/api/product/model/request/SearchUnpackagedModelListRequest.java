package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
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
@Builder(builderClassName = "Builder")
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

    private SearchUnpackagedModelListRequest(
            Integer pageSize,
            String cursor,
            Long itemId,
            String itemName,
            Long modelId,
            String unpackagedSkuId) {
        this.pageSize = pageSize;
        this.cursor = cursor == null ? "" : cursor;
        this.itemId = itemId;
        this.itemName = itemName;
        this.modelId = modelId;
        this.unpackagedSkuId = unpackagedSkuId;
        validate();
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
}