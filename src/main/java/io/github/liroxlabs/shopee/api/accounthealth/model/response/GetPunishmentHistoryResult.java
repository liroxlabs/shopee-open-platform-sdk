package io.github.liroxlabs.shopee.api.accounthealth.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.account_health.get_punishment_history}
 * ({@code GET /api/v2/account_health/get_punishment_history}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPunishmentHistoryResult {

    /** The punishment records of the current quarter. */
    private List<PunishmentEntry> punishmentList;

    /** Total number of punishment records. */
    private Integer totalCount;

    /** One punishment record. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PunishmentEntry {

        /** The time when the punishment was issued. */
        private Long issueTime;

        private Long startTime;

        private Long endTime;

        /** The punishment type. */
        private Integer punishmentType;

        /** The reason (tier) of the punishment. */
        private Integer reason;

        /** Reference ID of this record. */
        private Long referenceId;

        /** Listing limit value (listing limit punishments only). */
        private Integer listingLimit;

        /** Order limit percentage (order limit punishments only). */
        private String orderLimit;
    }
}