package io.github.liroxlabs.shopee.api.accounthealth.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.account_health.get_penalty_point_history}
 * ({@code GET /api/v2/account_health/get_penalty_point_history}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPenaltyPointHistoryResult {

    /** The penalty point records of the current quarter. */
    private List<PenaltyPointEntry> penaltyPointList;

    /** Total number of penalty point records. */
    private Integer totalCount;

    /** One penalty point record. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PenaltyPointEntry {

        /** The time when the penalty points were issued. */
        private Long issueTime;

        /** The latest penalty points (after appeal). */
        private Integer latestPointNum;

        /** The original penalty points. */
        private Integer originalPointNum;

        /** Reference ID of this record. */
        private Long referenceId;

        /** The violation type. */
        private Integer violationType;
    }
}