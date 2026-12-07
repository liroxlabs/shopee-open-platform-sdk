package io.github.liroxlabs.shopee.api.order.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.order.download_fbs_invoices}
 * (the {@code response} object).
 *
 * <p>The document can only be downloaded once the corresponding task status
 * is READY; the link expires 30 minutes after being generated.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DownloadFbsInvoicesResult {

    /** The task identifier the document belongs to. */
    private Long requestId;

    /** The download link of the FBS invoice document. */
    private String fileLink;
}