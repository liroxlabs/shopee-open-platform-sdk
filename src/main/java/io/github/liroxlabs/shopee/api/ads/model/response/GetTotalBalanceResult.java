package io.github.liroxlabs.shopee.api.ads.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ads.get_total_balance}: the shop's ads credit
 * balance.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetTotalBalanceResult {

    /** Timestamp of the balance snapshot. */
    private Long dataTimestamp;

    /** Seller's ads credit balance, including paid and free credits. */
    private Double totalBalance;
}