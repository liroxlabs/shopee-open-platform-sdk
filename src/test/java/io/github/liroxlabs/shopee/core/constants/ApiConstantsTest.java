package io.github.liroxlabs.shopee.core.constants;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Matrix for {@link ApiConstants#isPartnerKeyError} - the trigger for the
 *  one-shot key reload + retry in {@code ShopeeClient}. */
class ApiConstantsTest {

    @Test
    void partnerKeyErrorsMatchBothPrefixForms() {
        assertTrue(ApiConstants.isPartnerKeyError("error_partner_key_expired"));
        assertTrue(ApiConstants.isPartnerKeyError("common.error_partner_key_expired"));
        assertTrue(ApiConstants.isPartnerKeyError("error_sign"));
        assertTrue(ApiConstants.isPartnerKeyError("common.error_sign"));
        assertTrue(ApiConstants.isPartnerKeyError(ApiConstants.ERROR_PARTNER_KEY_EXPIRED));
        assertTrue(ApiConstants.isPartnerKeyError(ApiConstants.ERROR_SIGN));
    }

    @Test
    void unrelatedErrorsDoNotMatch() {
        assertFalse(ApiConstants.isPartnerKeyError(null));
        assertFalse(ApiConstants.isPartnerKeyError(""));
        // token problems and clock skew must not trigger a key reload
        assertFalse(ApiConstants.isPartnerKeyError("common.error_auth"));
        assertFalse(ApiConstants.isPartnerKeyError("error_auth"));
        assertFalse(ApiConstants.isPartnerKeyError("error_param"));
        assertFalse(ApiConstants.isPartnerKeyError("order.order_list_invalid_time"));
        // near-misses: not the exact codes
        assertFalse(ApiConstants.isPartnerKeyError("error_partner_key"));
        assertFalse(ApiConstants.isPartnerKeyError("error_signature"));
        assertFalse(ApiConstants.isPartnerKeyError("error_sign_invalid"));
    }
}
