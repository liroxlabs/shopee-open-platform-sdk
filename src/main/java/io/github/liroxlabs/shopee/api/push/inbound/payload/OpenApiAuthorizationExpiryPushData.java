package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Inbound push payload for {@code open_api_authorization_expiry}
 * (mechanism code {@code 12}, Shopee Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/12">push-mechanism/12</a>.
 * Warns that merchant / shop / user credentials are about to expire; the push
 * is paged — when {@code totalPage} > {@code pageNo}, more pushes follow.
 * The envelope carries no {@code shop_id}. Fields follow the Push Parameters
 * table (test fixtures are synthetic).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class OpenApiAuthorizationExpiryPushData {

    public OpenApiAuthorizationExpiryPushData() {
    }

    /** Merchant ids expiring soon. */
    private List<Long> merchantExpireSoon;

    /** Shop ids expiring soon. */
    private List<Long> shopExpireSoon;

    /** User ids expiring soon. */
    private List<Long> userExpireSoon;

    /** Expiry threshold in epoch seconds (everything expires before this). */
    private Long expireBefore;

    /** Current page (1-based). */
    private Integer pageNo;

    /** Total pages for this expiry batch. */
    private Integer totalPage;
}