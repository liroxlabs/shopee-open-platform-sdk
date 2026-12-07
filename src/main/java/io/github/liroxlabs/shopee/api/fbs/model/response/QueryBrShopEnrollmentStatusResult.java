package io.github.liroxlabs.shopee.api.fbs.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.fbs.query_br_shop_enrollment_status}: the FBS
 * enrollment status of the shop (BR).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class QueryBrShopEnrollmentStatusResult {

    /** 1 = enable enrollment. */
    public static final int STATUS_ENABLE = 1;
    /** 2 = disable enrollment. */
    public static final int STATUS_DISABLE = 2;
    /** 3 = already enrolled. */
    public static final int STATUS_ENROLLED = 3;

    /** The shop id. */
    private Long shopId;

    /**
     * The enrollment status: 1 = enable enrollment, 2 = disable
     * enrollment, 3 = already enrolled.
     */
    private Integer enrollmentStatus;

    /** The time (unix seconds) from which the shop may enroll FBS. */
    private Long enableEnrollmentTime;

    public QueryBrShopEnrollmentStatusResult() {
    }
}