package io.github.liroxlabs.shopee.api.sbs.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sbs.get_fulfillment_mapping_inventory_list}: lists
 * the fulfillment mapping inventory (bundle/parent SKU relationships) of
 * the shop.
 *
 * <p>No parameter is strictly required: without {@code mtskuIds} the query
 * starts from the first page with a page size of 100.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetFulfillmentMappingInventoryListRequest {

    /** Maximum number of MTSKU ids per request. */
    public static final int MAX_MTSKU_IDS = 100;

    /**
     * The MTSKU ids (bundle or parent SKU) in a fulfillment mapping
     * relationship. Comma-separated, up to 100.
     */
    private List<String> mtskuIds;

    /** The page size (1..100, default 100). */
    private Long pageSize;

    /**
     * The cursor for the next page (returned by the previous response);
     * absent = first page.
     */
    private String nextCursor;

    private GetFulfillmentMappingInventoryListRequest(Builder b) {
        this.mtskuIds = b.mtskuIds;
        this.pageSize = b.pageSize;
        this.nextCursor = b.nextCursor;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        if (mtskuIds != null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < mtskuIds.size(); i++) {
                if (i > 0) {
                    sb.append(',');
                }
                sb.append(mtskuIds.get(i));
            }
            m.put("mtsku_ids", sb.toString());
        }
        if (pageSize != null) {
            m.put("page_size", String.valueOf(pageSize));
        }
        if (nextCursor != null) {
            m.put("next_cursor", nextCursor);
        }
        return m;
    }

    /** @throws IllegalArgumentException when fields are out of range */
    public void validate() {
        if (mtskuIds != null && mtskuIds.size() > MAX_MTSKU_IDS) {
            throw new IllegalArgumentException(
                    "at most " + MAX_MTSKU_IDS + " mtskuIds per request: "
                            + mtskuIds.size());
        }
        if (pageSize != null && (pageSize < 1 || pageSize > 100)) {
            throw new IllegalArgumentException("pageSize must be between 1 and 100: " + pageSize);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private List<String> mtskuIds;
        private Long pageSize;
        private String nextCursor;

        public Builder mtskuIds(List<String> mtskuIds) {
            this.mtskuIds = mtskuIds;
            return this;
        }

        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder nextCursor(String nextCursor) {
            this.nextCursor = nextCursor;
            return this;
        }

        public GetFulfillmentMappingInventoryListRequest build() {
            GetFulfillmentMappingInventoryListRequest request =
                    new GetFulfillmentMappingInventoryListRequest(this);
            request.validate();
            return request;
        }
    }
}