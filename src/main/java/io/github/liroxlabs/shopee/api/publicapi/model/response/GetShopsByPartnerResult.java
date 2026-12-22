package io.github.liroxlabs.shopee.api.publicapi.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.public.get_shops_by_partner}: the shops authorized
 * to the partner. Returned at the top level of the envelope (no
 * {@code response} wrapper).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopsByPartnerResult {

    /** The shops authorized to the partner. */
    private List<AuthedShopEntry> authedShopList;

    /** Whether the list has more than one page. */
    private Boolean more;

    /** One authorized shop. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AuthedShopEntry {

        /** The shop id. */
        private Long shopId;

        /** The shop's region. */
        private String region;

        /** The timestamp when the shop was authorized to the partner. */
        private Long authTime;

        /** The expiration time of the shop authorization. */
        private Long expireTime;

        /** The SIP affiliate shops of this shop. */
        private List<SipAffiShopEntry> sipAffiShops;

        public AuthedShopEntry() {
        }
    }

    /** One SIP affiliate shop. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SipAffiShopEntry {

        /** The affiliate shop's id. */
        private Long affiShopId;

        /** The affiliate shop's region. */
        private String region;

        public SipAffiShopEntry() {
        }
    }
}