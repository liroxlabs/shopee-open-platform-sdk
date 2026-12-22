package io.github.liroxlabs.shopee.api.ads.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.ads.list_gms_user_deleted_item}: lists the item ids
 * the user deleted from the shop's GMS campaign. Both parameters are
 * optional.
 */
@Builder(builderClassName = "Builder")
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

    private ListGmsUserDeletedItemRequest(Integer offset, Integer limit) {
        this.offset = offset;
        this.limit = limit;
        validate();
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
}