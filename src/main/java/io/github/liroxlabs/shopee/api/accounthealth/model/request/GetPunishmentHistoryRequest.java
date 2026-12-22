package io.github.liroxlabs.shopee.api.accounthealth.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.account_health.get_punishment_history}
 * ({@code GET /api/v2/account_health/get_punishment_history}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPunishmentHistoryRequest {

    /** Punishment ongoing. */
    public static final int STATUS_ONGOING = 1;

    /** Punishment ended. */
    public static final int STATUS_ENDED = 2;

    /** Maximum allowed page size. */
    public static final int MAX_PAGE_SIZE = 1000;

    /** Starts from 1. */
    private Integer pageNo;

    private Integer pageSize;

    /** 1 = ongoing, 2 = ended. */
    private Integer punishmentStatus;

    private GetPunishmentHistoryRequest(Integer pageNo, Integer pageSize, Integer punishmentStatus) {
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.punishmentStatus = punishmentStatus;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        m.put("punishment_status", String.valueOf(punishmentStatus));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (pageNo == null || pageNo < 1) {
            throw new IllegalArgumentException("pageNo is required (starts from 1)");
        }
        if (pageSize == null || pageSize < 1 || pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "pageSize is required (1.." + MAX_PAGE_SIZE + ")");
        }
        if (punishmentStatus == null
                || (punishmentStatus != STATUS_ONGOING && punishmentStatus != STATUS_ENDED)) {
            throw new IllegalArgumentException(
                    "punishmentStatus is required (1 = ongoing, 2 = ended)");
        }
    }
}