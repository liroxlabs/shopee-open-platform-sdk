package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.global_product.get_global_item_list}: list the
 * global items updated within a time range (page size 1..50).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetGlobalItemListRequest {

    /** Maximum page size per call. */
    public static final int MAX_PAGE_SIZE = 50;

    /** Pagination offset token (empty on the first page). */
    private String offset;

    /** Page size (required, 1..50). */
    private Integer pageSize;

    /** Start of the item update time range (seconds). */
    private Long updateTimeFrom;

    /** End of the item update time range (seconds). */
    private Long updateTimeTo;

    private GetGlobalItemListRequest(
            String offset,
            Integer pageSize,
            Long updateTimeFrom,
            Long updateTimeTo) {
        this.offset = offset;
        this.pageSize = pageSize;
        this.updateTimeFrom = updateTimeFrom;
        this.updateTimeTo = updateTimeTo;
        validate();
    }

    /** Query parameters of the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        if (offset != null && !offset.isEmpty()) {
            m.put("offset", offset);
        }
        m.put("page_size", String.valueOf(pageSize));
        if (updateTimeFrom != null) {
            m.put("update_time_from", String.valueOf(updateTimeFrom));
        }
        if (updateTimeTo != null) {
            m.put("update_time_to", String.valueOf(updateTimeTo));
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (pageSize == null || pageSize <= 0) {
            throw new IllegalArgumentException("pageSize is required");
        }
        if (pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "pageSize must be at most " + MAX_PAGE_SIZE);
        }
    }
}