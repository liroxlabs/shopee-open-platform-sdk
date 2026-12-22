package io.github.liroxlabs.shopee.api.voucher.model.request;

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
 * Request of {@code v2.voucher.get_voucher_list}
 * ({@code GET /api/v2/voucher/get_voucher_list}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVoucherListRequest {

    /** Status filter: all, ongoing, upcoming or expired. */
    @Builder.Default
    private String status = "all";

    /** Page number, starting from 1 (default 1, maximum 5000). */
    @Builder.Default
    private Integer pageNo = 1;

    /** Maximum entries per page (default 20, maximum 100). */
    @Builder.Default
    private Integer pageSize = 20;

    private static final List<String> STATUSES =
            Arrays.asList("all", "ongoing", "upcoming", "expired");

    private GetVoucherListRequest(String status, Integer pageNo, Integer pageSize) {
        this.status = status;
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        validate();
    }

    /** Query parameters (null values omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (status != null) {
            m.put("status", status);
        }
        if (pageNo != null) {
            m.put("page_no", String.valueOf(pageNo));
        }
        if (pageSize != null) {
            m.put("page_size", String.valueOf(pageSize));
        }
        return m;
    }

    /**
     * Validates the request.
     *
     * @throws IllegalArgumentException when the status or paging values
     *         are invalid
     */
    public void validate() {
        if (status == null || !STATUSES.contains(status)) {
            throw new IllegalArgumentException(
                    "status must be one of all/ongoing/upcoming/expired");
        }
        if (pageNo != null && (pageNo < 1 || pageNo > 5000)) {
            throw new IllegalArgumentException("pageNo must be between 1 and 5000");
        }
        if (pageSize != null && (pageSize < 1 || pageSize > 100)) {
            throw new IllegalArgumentException("pageSize must be between 1 and 100");
        }
    }
}