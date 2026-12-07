package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Inbound push payload for {@code shop_authorization_canceled_push}
 * (mechanism code {@code 2}, Shopee Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/16">push-mechanism/16</a>.
 * The envelope of these pushes carries {@code partner_id} instead of {@code shop_id}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ShopAuthorizationCanceledPushData {

    public ShopAuthorizationCanceledPushData() {
    }

    /** Cancelled shop id. */
    private Long shopId;

    /** Cancelled shop ids (batch cancellations). */
    private List<Long> shopIdList;

    /** Cancelled merchant id. */
    private Long merchantId;

    /** Cancelled merchant ids (batch cancellations). */
    private List<Long> merchantIdList;

    /** Cancelled user id. */
    private Long userId;

    /** Cancelled user ids (batch cancellations). */
    private List<Long> userIdList;

    /** Cancellation type, e.g. "user cancel shop authorization". */
    private String authorizeType;

    /** Human readable result description. */
    private String extra;

    /** Main account id the cancellation belongs to. */
    private Long mainAccountId;

    /** 1 = success. */
    private Integer success;
}