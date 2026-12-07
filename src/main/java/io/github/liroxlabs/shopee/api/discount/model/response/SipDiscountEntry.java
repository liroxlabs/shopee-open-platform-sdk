package io.github.liroxlabs.shopee.api.discount.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One SIP affiliate shop discount, shared by
 * {@code v2.discount.get_sip_discounts} (list entry) and
 * {@code set_sip_discount} (single result).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SipDiscountEntry {

    /** The region of the SIP affiliate shop. */
    private String region;

    /** upcoming / ongoing (expired discounts are excluded). */
    private String status;

    /** The discount rate set for the region. */
    private Integer sipDiscountRate;

    /** UNIX seconds. */
    private Long startTime;

    /** UNIX seconds. */
    private Long endTime;

    /** UNIX seconds. */
    private Long createTime;

    /** UNIX seconds. */
    private Long updateTime;
}