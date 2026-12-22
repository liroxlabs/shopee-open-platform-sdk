package io.github.liroxlabs.shopee.api.payment.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.payment.get_escrow_detail}
 * ({@code GET /api/v2/payment/get_escrow_detail}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetEscrowDetailResult {

    /** Shopee's unique identifier for the order. */
    private String orderSn;

    /** The username of the buyer. */
    private String buyerUserName;

    /** The list of return serial numbers of the order. */
    private List<String> returnOrderSnList;

    /** The order income breakdown. */
    private EscrowOrderIncomeEntry orderIncome;

    /** The buyer payment snapshot at checkout. */
    private EscrowBuyerPaymentInfoEntry buyerPaymentInfo;
}