package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.get_global_item_list}: list the
 * global items updated within a time range (page size 1..50).
 */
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

    private GetGlobalItemListRequest(Builder b) {
        this.offset = b.offset;
        this.pageSize = b.pageSize;
        this.updateTimeFrom = b.updateTimeFrom;
        this.updateTimeTo = b.updateTimeTo;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String offset;
        private Integer pageSize;
        private Long updateTimeFrom;
        private Long updateTimeTo;

        public Builder offset(String offset) {
            this.offset = offset;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder updateTimeFrom(Long updateTimeFrom) {
            this.updateTimeFrom = updateTimeFrom;
            return this;
        }

        public Builder updateTimeTo(Long updateTimeTo) {
            this.updateTimeTo = updateTimeTo;
            return this;
        }

        public GetGlobalItemListRequest build() {
            GetGlobalItemListRequest request =
                    new GetGlobalItemListRequest(this);
            request.validate();
            return request;
        }
    }
}