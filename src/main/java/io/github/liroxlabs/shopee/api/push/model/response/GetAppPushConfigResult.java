package io.github.liroxlabs.shopee.api.push.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.push.get_app_push_config}
 * ({@code GET /api/v2/push/get_app_push_config}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAppPushConfigResult {

    /** The callback url of the push mechanism. */
    private String callbackUrl;

    /** Live push status: Normal, Warning, Suspended. */
    private String livePushStatus;

    /** Live push suspended time (only meaningful when status is suspended). */
    private Long suspendedTime;

    /** Shops that must not receive any push message. */
    private List<Long> blockedShopId;

    /** Push config ids that are turned on. */
    private List<Integer> pushConfigOnList;

    /** Push config ids that are turned off. */
    private List<Integer> pushConfigOffList;
}