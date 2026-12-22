package io.github.liroxlabs.shopee.api.chat.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.sellerchat.get_conversation_list}
 * ({@code GET /api/v2/sellerchat/get_conversation_list}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetConversationListRequest {

    /** older or latest, relative to {@code nextTimestampNano}. */
    @Builder.Default
    private String direction = "older";

    /** Conversation filter: all, pinned or unread. */
    @Builder.Default
    private String type = "all";

    /** Timestamp (nanoseconds) the pagination starts from. */
    private Long nextTimestampNano;

    /** Page size; default 25, maximum 60. */
    @Builder.Default
    private Integer pageSize = 25;

    /** 0 = seller-buyer chat (default), 11 = seller-affiliate chat. */
    @Builder.Default
    private Integer businessType = 0;

    private static final List<String> DIRECTIONS = Arrays.asList("older", "latest");
    private static final List<String> TYPES = Arrays.asList("all", "pinned", "unread");

    private GetConversationListRequest(
            String direction,
            String type,
            Long nextTimestampNano,
            Integer pageSize,
            Integer businessType) {
        this.direction = direction;
        this.type = type;
        this.nextTimestampNano = nextTimestampNano;
        this.pageSize = pageSize;
        this.businessType = businessType;
        validate();
    }

    /** Query parameters (nulls omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (direction != null) {
            m.put("direction", direction);
        }
        if (type != null) {
            m.put("type", type);
        }
        if (nextTimestampNano != null) {
            m.put("next_timestamp_nano", String.valueOf(nextTimestampNano));
        }
        if (pageSize != null) {
            m.put("page_size", String.valueOf(pageSize));
        }
        if (businessType != null) {
            m.put("business_type", String.valueOf(businessType));
        }
        return m;
    }

    /**
     * @throws IllegalArgumentException when direction/type is unknown or
     *         the page size is out of range
     */
    public void validate() {
        if (direction == null || !DIRECTIONS.contains(direction)) {
            throw new IllegalArgumentException("direction must be older or latest");
        }
        if (type == null || !TYPES.contains(type)) {
            throw new IllegalArgumentException("type must be all, pinned or unread");
        }
        if (pageSize != null && (pageSize < 1 || pageSize > 60)) {
            throw new IllegalArgumentException("pageSize must be between 1 and 60");
        }
    }
}