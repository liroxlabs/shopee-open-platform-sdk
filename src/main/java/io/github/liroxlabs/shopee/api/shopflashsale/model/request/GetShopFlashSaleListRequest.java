package io.github.liroxlabs.shopee.api.shopflashsale.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.shop_flash_sale.get_shop_flash_sale_list}
 * ({@code GET /api/v2/shop_flash_sale/get_shop_flash_sale_list}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopFlashSaleListRequest {

    /** Maximum allowed offset. */
    public static final long MAX_OFFSET = 1000L;

    /** Maximum allowed page size. */
    public static final long MAX_LIMIT = 100L;

    /** 0 = all states, 1 = upcoming, 2 = ongoing, 3 = expired. */
    private Integer type;

    private Long startTime;

    private Long endTime;

    /** 0..1000. */
    private Long offset;

    /** 1..100. */
    private Long limit;

    private GetShopFlashSaleListRequest(
            Integer type,
            Long startTime,
            Long endTime,
            Long offset,
            Long limit) {
        this.type = type;
        this.startTime = startTime;
        this.endTime = endTime;
        this.offset = offset;
        this.limit = limit;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("type", String.valueOf(type));
        m.put("start_time", String.valueOf(startTime));
        m.put("end_time", String.valueOf(endTime));
        m.put("offset", String.valueOf(offset));
        m.put("limit", String.valueOf(limit));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (type == null || type < 0 || type > 3) {
            throw new IllegalArgumentException("type is required (0..3)");
        }
        if (startTime == null || startTime <= 0L) {
            throw new IllegalArgumentException("startTime is required");
        }
        if (endTime == null || endTime <= 0L) {
            throw new IllegalArgumentException("endTime is required");
        }
        if (endTime <= startTime) {
            throw new IllegalArgumentException("endTime must be greater than startTime");
        }
        if (offset == null || offset < 0L || offset > MAX_OFFSET) {
            throw new IllegalArgumentException("offset is required (0.." + MAX_OFFSET + ")");
        }
        if (limit == null || limit < 1L || limit > MAX_LIMIT) {
            throw new IllegalArgumentException("limit is required (1.." + MAX_LIMIT + ")");
        }
    }
}