package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code fbs_br_invoice_issued_push}
 * (mechanism code {@code 31}, Fulfillment by Shopee Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/41">push-mechanism/41</a>.
 * Notifies that an FBS (Brazil) invoice was issued. The doc sample is
 * truncated in the source documentation; fields follow the Push Parameters
 * table (test fixtures are synthetic). The doc additionally lists an
 * envelope-level {@code update_time}, which the receiver ignores.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class FbsBrInvoiceIssuedPushData {

    /** Document type, e.g. "Sale". */
    private String documentType;

    /** Order number. */
    private String orderSn;

    /** Issue date in epoch seconds. */
    private Long issueDate;
}