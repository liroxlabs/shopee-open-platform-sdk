package io.github.liroxlabs.shopee.api.accounthealth.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.account_health.get_punishment_history}
 * ({@code GET /api/v2/account_health/get_punishment_history}).
 */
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

    private GetPunishmentHistoryRequest(Builder b) {
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.punishmentStatus = b.punishmentStatus;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer pageNo;
        private Integer pageSize;
        private Integer punishmentStatus;

        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder punishmentStatus(Integer punishmentStatus) {
            this.punishmentStatus = punishmentStatus;
            return this;
        }

        public GetPunishmentHistoryRequest build() {
            GetPunishmentHistoryRequest request = new GetPunishmentHistoryRequest(this);
            request.validate();
            return request;
        }
    }
}