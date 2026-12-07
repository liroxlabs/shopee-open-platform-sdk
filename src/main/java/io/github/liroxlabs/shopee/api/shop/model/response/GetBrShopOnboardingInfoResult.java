package io.github.liroxlabs.shopee.api.shop.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.shop.get_br_shop_onboarding_info}: KYC onboarding
 * information of a BR shop.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBrShopOnboardingInfoResult {

    /**
     * Type of the shop's tax ID: 1 = Personal seller (CPF),
     * 2 = Company seller (CNPJ).
     */
    private Integer taxIdType;

    /** The shop's tax ID. */
    private String taxId;

    /** CPF number (only when tax_id_type = 1). */
    private String cpfId;

    /** CNPJ number (only when tax_id_type = 2). */
    private String cnpjId;

    /** Full name of the individual seller (tax_id_type = 1). */
    private String name;

    /** Legal name of the company seller (tax_id_type = 2). */
    private String legalEntityName;

    /** Birthday of the individual seller (Unix timestamp). */
    private Long birthday;

    /** Birthday formatted as YYYY-MM-DD. */
    private String birthdayStr;

    /** State registration number of the shop. */
    private String stateRegistration;

    /** Billing address details. */
    private BillingAddressEntry billingAddress;

    /** Status of the current KYC onboarding process. */
    private Integer onboardingStatus;

    /** Timestamp when the onboarding information was submitted. */
    private Long submissionTime;

    /** Nationality of the individual seller (tax_id_type = 1). */
    private String nationality;

    /** Main CNAE code. */
    private String cnaeMain;

    /** Secondary CNAE code (JSON array serialized as a string). */
    private String cnaeSecondary;

    /** MEI verification result: "0" = No, "1" = Yes. */
    private String meiCheck;

    /** Whether the shop has passed KYC verification. */
    private Boolean onboardingPassed;

    /** Billing address of the shop. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BillingAddressEntry {

        private String state;

        private String city;

        private String address;

        private String zipcode;

        private String neighborhood;

        /** Name carried by the official response sample. */
        private String name;

        /** Phone carried by the official response sample. */
        private String phone;
    }
}