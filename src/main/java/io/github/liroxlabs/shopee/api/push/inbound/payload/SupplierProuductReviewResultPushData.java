package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code supplier_prouduct_review_result_push}
 * (mechanism code {@code 19}, Consignment Service Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/23">push-mechanism/23</a>.
 * Reports the review result of a supplier consignment product.
 * The class name mirrors the platform's own spelling ("prouduct" — a typo in
 * the official docs) so it can be grepped 1:1 against the documentation.
 * The doc sample is truncated in the source documentation; fields follow the
 * Push Parameters table (test fixtures are synthetic).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SupplierProuductReviewResultPushData {

    public SupplierProuductReviewResultPushData() {
    }

    /** Supplier product id. */
    private String supplierProductId;

    /** Supplier product model id. */
    private String supplierProductModelId;

    /** Review result, e.g. "Selected", "Rejected". */
    private String approvalResult;

    /** Review time in epoch seconds. */
    private Long approvalTime;
}