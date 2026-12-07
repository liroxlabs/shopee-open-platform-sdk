package io.github.liroxlabs.shopee.api.installation;

/**
 * Canned response fixtures for the Installation module tests.
 * Each constant is the official doc sample (response_sample[0]) of the
 * matching endpoint, verbatim: a plain success envelope with no data
 * field.
 */
public final class InstallationFixtures {

    private InstallationFixtures() {
    }

    public static final String RECEIVE_INSTALLATION_ORDER_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"80b43aec4bb30ae7444b06c8f8036c00\"\n}";

    public static final String VALIDATE_INSTALLATION_OTP_CODE_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"80b43aec4bb30ae7444b06c8f8036c00\"\n}";

}