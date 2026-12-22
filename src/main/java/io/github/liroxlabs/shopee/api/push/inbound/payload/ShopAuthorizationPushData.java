package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Inbound push payload for {@code shop_authorization_push}
 * (mechanism code {@code 1}, Shopee Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/15">push-mechanism/15</a>.
 * The envelope of these pushes carries {@code partner_id} instead of {@code shop_id}.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ShopAuthorizationPushData {

    /** Authorised shop id. */
    private Long shopId;

    /** Authorised shop ids (batch authorisations). */
    private List<Long> shopIdList;

    /** Authorised merchant id. */
    private Long merchantId;

    /** Authorised merchant ids (batch authorisations). */
    private List<Long> merchantIdList;

    /** Authorisation type, e.g. "shop authorization by user". */
    private String authorizeType;

    /** Human readable result description. */
    private String extra;

    /** Main account id the authorisation belongs to. */
    private Long mainAccountId;

    /** 1 = success. */
    private Integer success;
}