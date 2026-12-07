package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.product.enums.ItemStatus;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_item_list}
 * ({@code GET /api/v2/product/get_item_list}).
 *
 * <p>{@code itemStatus} is sent as repeated query parameters
 * ({@code item_status=NORMAL&item_status=BANNED}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetItemListRequest {

    private final long offset;
    private final int pageSize;
    private final long updateTimeFrom;
    private final long updateTimeTo;
    private final List<ItemStatus> itemStatus;

    private GetItemListRequest(Builder b) {
        this.offset = b.offset;
        this.pageSize = b.pageSize;
        this.updateTimeFrom = b.updateTimeFrom;
        this.updateTimeTo = b.updateTimeTo;
        this.itemStatus = b.itemStatus == null
                ? null
                : java.util.Collections.unmodifiableList(new ArrayList<ItemStatus>(b.itemStatus));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Business query parameters (null fields omitted); item_status is repeated. */
    public Map<String, List<String>> toQueryParamsMulti() {
        Map<String, List<String>> m = new LinkedHashMap<String, List<String>>();
        m.put("offset", single(String.valueOf(offset)));
        m.put("page_size", single(String.valueOf(pageSize)));
        m.put("update_time_from", single(String.valueOf(updateTimeFrom)));
        m.put("update_time_to", single(String.valueOf(updateTimeTo)));
        if (itemStatus != null && !itemStatus.isEmpty()) {
            List<String> values = new ArrayList<String>();
            for (ItemStatus status : itemStatus) {
                if (status != null && status.value() != null) {
                    values.add(status.value());
                }
            }
            m.put("item_status", values);
        }
        return m;
    }

    private static List<String> single(String value) {
        List<String> list = new ArrayList<String>(1);
        list.add(value);
        return list;
    }

    public void validate() {
        if (offset < 0) {
            throw new IllegalArgumentException("offset must be >= 0");
        }
        if (pageSize < 1 || pageSize > 100) {
            throw new IllegalArgumentException("pageSize must be between 1 and 100");
        }
        if (updateTimeFrom <= 0) {
            throw new IllegalArgumentException("updateTimeFrom is required (unix seconds)");
        }
        if (updateTimeTo <= 0) {
            throw new IllegalArgumentException("updateTimeTo is required (unix seconds)");
        }
        if (updateTimeTo < updateTimeFrom) {
            throw new IllegalArgumentException("updateTimeTo must be >= updateTimeFrom");
        }
        if (itemStatus == null || itemStatus.isEmpty()) {
            throw new IllegalArgumentException("itemStatus must not be empty");
        }
    }

    public static final class Builder {

        private long offset;
        private int pageSize;
        private long updateTimeFrom;
        private long updateTimeTo;
        private List<ItemStatus> itemStatus;

        /** Starting entry of this call (default 0). */
        public Builder offset(long offset) {
            this.offset = offset;
            return this;
        }

        /** Entries per page, 1-100. */
        public Builder pageSize(int pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /** Required: earliest item update time (unix seconds). */
        public Builder updateTimeFrom(long updateTimeFrom) {
            this.updateTimeFrom = updateTimeFrom;
            return this;
        }

        /** Required: latest item update time (unix seconds). */
        public Builder updateTimeTo(long updateTimeTo) {
            this.updateTimeTo = updateTimeTo;
            return this;
        }

        /** Required: statuses to include (one or several). */
        public Builder itemStatus(List<ItemStatus> itemStatus) {
            this.itemStatus = itemStatus;
            return this;
        }

        public Builder itemStatus(ItemStatus... itemStatus) {
            return itemStatus(itemStatus == null ? null : java.util.Arrays.asList(itemStatus));
        }

        public GetItemListRequest build() {
            GetItemListRequest request = new GetItemListRequest(this);
            request.validate();
            return request;
        }
    }
}