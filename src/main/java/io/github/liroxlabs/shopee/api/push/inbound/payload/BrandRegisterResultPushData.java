package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code brand_register_result}
 * (mechanism code {@code 13}, Product Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/13">push-mechanism/13</a>.
 * Reports the result of a brand registration request.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BrandRegisterResultPushData {

    /** Shop that requested the registration. */
    private Long shopId;

    /** Brand being registered. */
    private Brand registerBrand;

    /** Registration result. */
    private RegisterResult registerResult;

    /** Combined brand when the registration was matched to an existing one. */
    private Brand combinedBrand;

    /** A brand reference. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class Brand {

        public Brand() {
        }

        /** Brand id. */
        private Long brandId;

        /** Brand name. */
        private String brandName;
    }

    /** Registration outcome. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class RegisterResult {

        public RegisterResult() {
        }

        /** Result, e.g. "success", "failed". */
        private String result;

        /** Failure reason when applicable. */
        private String reason;
    }
}