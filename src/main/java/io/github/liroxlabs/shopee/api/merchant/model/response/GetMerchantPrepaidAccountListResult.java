package io.github.liroxlabs.shopee.api.merchant.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.merchant.get_merchant_prepaid_account_list}
 * ({@code GET /api/v2/merchant/get_merchant_prepaid_account_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMerchantPrepaidAccountListResult {

    /** Total number of prepaid accounts. */
    private Integer total;

    /** The prepaid accounts of the merchant. */
    private List<PrepaidAccountEntry> list;

    /** Whether the list is more than one page. */
    private Boolean more;

    /** One e-waybill prepaid account. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PrepaidAccountEntry {

        /** Record ID. */
        private Long prepaidAccountId;

        /** Courier company key. */
        private String prepaidAccountCourierKey;

        /** Courier company name. */
        private String prepaidAccountCourierName;

        /** Prepaid account number. */
        private String prepaidAccountPartnerId;

        /** Prepaid account password (masked by the platform). */
        private String prepaidAccountPartnerKey;

        /** Partner secret (masked by the platform). */
        private String prepaidAccountPartnerSecret;

        /** Customer account name of the e-waybill. */
        private String prepaidAccountPartnerName;

        /** Branch name. */
        private String prepaidAccountPartnerNet;

        /** Carrier code. */
        private String prepaidAccountPartnerCode;

        /** Delivery agent name. */
        private String prepaidAccountCheckMan;

        /** Whether this is the default prepaid account. */
        private Boolean prepaidAccountIsDefault;
    }
}