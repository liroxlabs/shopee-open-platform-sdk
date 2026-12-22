package io.github.liroxlabs.shopee.api.publicapi.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.public.get_merchants_by_partner}: the merchants
 * authorized to the partner. Returned at the top level of the envelope (no
 * {@code response} wrapper).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMerchantsByPartnerResult {

    /** The merchants authorized to the partner. */
    private List<AuthedMerchantEntry> authedMerchantList;

    /** Whether the list has more than one page. */
    private Boolean more;

    /** One authorized merchant. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AuthedMerchantEntry {

        /** The merchant id. */
        private Long merchantId;

        /** The merchant's region. */
        private String region;

        /** The timestamp when the merchant was authorized to the partner. */
        private Long authTime;

        /** The expiration time of the merchant authorization. */
        private Long expireTime;

        public AuthedMerchantEntry() {
        }
    }
}