package io.github.liroxlabs.shopee.api.ads.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ads.list_gms_user_deleted_item}: lists the item ids
 * the user deleted from the shop's GMS campaign. Both parameters are
 * optional.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ListGmsUserDeletedItemRequest {

    /** Maximum number of records per page. */
    public static final int MAX_LIMIT = 100;

    /** Number of records to skip. Default 0. */
    private Integer offset;

    /** Maximum number of records to return. Default 50, max 100. */
    private Integer limit;

    private ListGmsUserDeletedItemRequest(Builder b) {
        this.offset = b.offset;
        this.limit = b.limit;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        if (offset != null) {
            m.put("offset", offset);
        }
        if (limit != null) {
            m.put("limit", limit);
        }
        return m;
    }

    /** @throws IllegalArgumentException when fields are invalid */
    public void validate() {
        if (offset != null && offset < 0) {
            throw new IllegalArgumentException("offset must be >= 0: " + offset);
        }
        if (limit != null && (limit <= 0 || limit > MAX_LIMIT)) {
            throw new IllegalArgumentException("limit must be 1-"
                    + MAX_LIMIT + ": " + limit);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer offset;
        private Integer limit;

        public Builder offset(Integer offset) {
            this.offset = offset;
            return this;
        }

        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        public ListGmsUserDeletedItemRequest build() {
            ListGmsUserDeletedItemRequest request =
                    new ListGmsUserDeletedItemRequest(this);
            request.validate();
            return request;
        }
    }
}