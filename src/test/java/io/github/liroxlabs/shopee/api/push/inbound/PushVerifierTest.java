package io.github.liroxlabs.shopee.api.push.inbound;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for {@link PushVerifier}.
 *
 * <p>The golden vectors were generated independently with Node.js
 * {@code crypto.createHmac('sha256', key)} (see
 * {@code docs/api-docs/push/hmac-golden.cjs}) using the fake partner key from
 * the project's test credentials — no production values are involved.
 */
class PushVerifierTest {

    private static final String PARTNER_KEY = "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final String CALLBACK_URL = "https://example.com/push/callback";
    private static final String BODY = "{\"data\":{\"ordersn\":\"220810QSK8S7BX\",\"status\":\"PROCESSED\","
            + "\"update_time\":1660123127},\"shop_id\":727720655,\"code\":3,\"timestamp\":1660123127}";

    /** HMAC-SHA256 hex of url + "|" + body with the fake partner key (Node golden). */
    private static final String GOLDEN_SIG = "d4081cfb39498b5f10b206566d8e20d4fa6d9ff3d27a722a25cff917cbc867b9";

    /** Signature of the tampered body computed with the RIGHT key (Node golden). */
    private static final String BODY_TAMPERED = BODY.replace("PROCESSED", "PAID");
    private static final String SIG_TAMPERED_BODY_RIGHT_KEY =
            "8e6a095f73337e270c8ec429d11cdec845f4a9a0c682c9c4732901791dec0241";

    /** Signature of the original body computed with a WRONG key (Node golden). */
    private static final String SIG_WRONG_KEY = "7198cc8cb39243c93f74464894c8b52426796db61e691db50b14efafefe7308d";

    @Test
    void signMatchesNodeGoldenVector() {
        assertEquals(GOLDEN_SIG, PushVerifier.sign(CALLBACK_URL, BODY, PARTNER_KEY));
    }

    @Test
    void verifyAcceptsValidSignature() {
        String sig = PushVerifier.sign(CALLBACK_URL, BODY, PARTNER_KEY);
        assertTrue(PushVerifier.verify(CALLBACK_URL, BODY, PARTNER_KEY, sig));
    }

    @Test
    void verifyRejectsTamperedBody() {
        // Signature is correct for the TAMPERED body, not for the one we verify against.
        assertFalse(PushVerifier.verify(CALLBACK_URL, BODY, PARTNER_KEY, SIG_TAMPERED_BODY_RIGHT_KEY));
        // Sanity: it IS correct for the tampered body.
        assertTrue(PushVerifier.verify(CALLBACK_URL, BODY_TAMPERED, PARTNER_KEY, SIG_TAMPERED_BODY_RIGHT_KEY));
    }

    @Test
    void verifyRejectsWrongKey() {
        assertFalse(PushVerifier.verify(CALLBACK_URL, BODY, PARTNER_KEY, SIG_WRONG_KEY));
    }

    @Test
    void verifyRejectsMissingAuthorization() {
        assertFalse(PushVerifier.verify(CALLBACK_URL, BODY, PARTNER_KEY, null));
        assertFalse(PushVerifier.verify(CALLBACK_URL, BODY, PARTNER_KEY, ""));
        assertFalse(PushVerifier.verify(CALLBACK_URL, BODY, PARTNER_KEY, "   "));
    }

    @Test
    void signIsSafeWithNullParts() {
        // nulls are treated as empty strings — the method must not throw
        String sig = PushVerifier.sign(null, null, PARTNER_KEY);
        assertEquals(64, sig.length());
        assertTrue(sig.matches("[0-9a-f]{64}"));
    }

    @Test
    void verifyToleratesWhitespaceAroundAuthorization() {
        String sig = PushVerifier.sign(CALLBACK_URL, BODY, PARTNER_KEY);
        assertTrue(PushVerifier.verify(CALLBACK_URL, BODY, PARTNER_KEY, "  " + sig + "  "));
    }
}