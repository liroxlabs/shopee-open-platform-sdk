package io.github.liroxlabs.shopee.api.push;

import io.github.liroxlabs.shopee.api.push.model.request.ConfirmConsumedLostPushMessageRequest;
import io.github.liroxlabs.shopee.api.push.model.request.SetAppPushConfigRequest;
import io.github.liroxlabs.shopee.api.push.model.response.GetAppPushConfigResult;
import io.github.liroxlabs.shopee.api.push.model.response.GetLostPushMessageResult;
import io.github.liroxlabs.shopee.api.push.model.response.SetAppPushConfigResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.HttpMethod;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.push.*} (Push) endpoints of the Shopee
 * Open Platform.
 *
 * <p>Every method is available in three overloads:
 * <ol>
 *   <li>{@code (…, long shopId, String accessToken)} - explicit token,</li>
 *   <li>{@code (…, long shopId)} - token resolved from the
 *       {@code ShopRegistry},</li>
 *   <li>{@code (…, String shopAlias)} - shop resolved from the
 *       {@code ShopRegistry} by alias.</li>
 * </ol>
 *
 * <p>Implements the following 4 endpoints:
 * <ul>
 *   <li>{@code v2.push.set_app_push_config}</li>
 *   <li>{@code v2.push.get_app_push_config}</li>
 *   <li>{@code v2.push.get_lost_push_message}</li>
 *   <li>{@code v2.push.confirm_consumed_lost_push_message}</li>
 * </ul>
 */
public class ShopeePushApi {

    private static final String PATH_SET_APP_PUSH_CONFIG =
            "/api/v2/push/set_app_push_config";
    private static final String PATH_GET_APP_PUSH_CONFIG =
            "/api/v2/push/get_app_push_config";
    private static final String PATH_GET_LOST_PUSH_MESSAGE =
            "/api/v2/push/get_lost_push_message";
    private static final String PATH_CONFIRM_CONSUMED_LOST_PUSH_MESSAGE =
            "/api/v2/push/confirm_consumed_lost_push_message";

    private final ShopeeClient client;

    public ShopeePushApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.push.set_app_push_config
    // ------------------------------------------------------------------

    /** Set the app push config (explicit access token). */
    public ShopeeApiResponse<SetAppPushConfigResult> setAppPushConfig(
            SetAppPushConfigRequest request, long shopId, String accessToken) {
        return setAppPushConfig(request, ShopTarget.of(shopId, accessToken));
    }

    /** Set the app push config; shop resolved by shopId. */
    public ShopeeApiResponse<SetAppPushConfigResult> setAppPushConfig(
            SetAppPushConfigRequest request, long shopId) {
        return setAppPushConfig(request, client.registry().target(shopId));
    }

    /** Set the app push config; shop resolved by alias. */
    public ShopeeApiResponse<SetAppPushConfigResult> setAppPushConfig(
            SetAppPushConfigRequest request, String shopAlias) {
        return setAppPushConfig(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<SetAppPushConfigResult> setAppPushConfig(
            SetAppPushConfigRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SET_APP_PUSH_CONFIG,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, SetAppPushConfigResult.class);
    }

    // ------------------------------------------------------------------
    // v2.push.get_app_push_config
    // ------------------------------------------------------------------

    /** Get the app push config (explicit access token). */
    public ShopeeApiResponse<GetAppPushConfigResult> getAppPushConfig(
            long shopId, String accessToken) {
        return getAppPushConfig(ShopTarget.of(shopId, accessToken));
    }

    /** Get the app push config; shop resolved by shopId. */
    public ShopeeApiResponse<GetAppPushConfigResult> getAppPushConfig(long shopId) {
        return getAppPushConfig(client.registry().target(shopId));
    }

    /** Get the app push config; shop resolved by alias. */
    public ShopeeApiResponse<GetAppPushConfigResult> getAppPushConfig(String shopAlias) {
        return getAppPushConfig(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetAppPushConfigResult> getAppPushConfig(
            ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_APP_PUSH_CONFIG).apiType(ApiType.SHOP)
                .method(HttpMethod.GET)
                .scopeId(target.getScopeId())
                .build();
        return client.execute(target, apiRequest, GetAppPushConfigResult.class);
    }

    // ------------------------------------------------------------------
    // v2.push.get_lost_push_message
    // ------------------------------------------------------------------

    /** Get the lost push messages (explicit access token). */
    public ShopeeApiResponse<GetLostPushMessageResult> getLostPushMessage(
            long shopId, String accessToken) {
        return getLostPushMessage(ShopTarget.of(shopId, accessToken));
    }

    /** Get the lost push messages; shop resolved by shopId. */
    public ShopeeApiResponse<GetLostPushMessageResult> getLostPushMessage(long shopId) {
        return getLostPushMessage(client.registry().target(shopId));
    }

    /** Get the lost push messages; shop resolved by alias. */
    public ShopeeApiResponse<GetLostPushMessageResult> getLostPushMessage(String shopAlias) {
        return getLostPushMessage(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetLostPushMessageResult> getLostPushMessage(
            ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_LOST_PUSH_MESSAGE).apiType(ApiType.SHOP)
                .method(HttpMethod.GET)
                .scopeId(target.getScopeId())
                .build();
        return client.execute(target, apiRequest, GetLostPushMessageResult.class);
    }

    // ------------------------------------------------------------------
    // v2.push.confirm_consumed_lost_push_message
    // ------------------------------------------------------------------

    /** Confirm that the lost push messages were consumed (explicit access token). */
    public ShopeeApiResponse<Void> confirmConsumedLostPushMessage(
            ConfirmConsumedLostPushMessageRequest request, long shopId,
            String accessToken) {
        return confirmConsumedLostPushMessage(
                request, ShopTarget.of(shopId, accessToken));
    }

    /** Confirm that the lost push messages were consumed; shop resolved by shopId. */
    public ShopeeApiResponse<Void> confirmConsumedLostPushMessage(
            ConfirmConsumedLostPushMessageRequest request, long shopId) {
        return confirmConsumedLostPushMessage(
                request, client.registry().target(shopId));
    }

    /** Confirm that the lost push messages were consumed; shop resolved by alias. */
    public ShopeeApiResponse<Void> confirmConsumedLostPushMessage(
            ConfirmConsumedLostPushMessageRequest request, String shopAlias) {
        return confirmConsumedLostPushMessage(
                request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> confirmConsumedLostPushMessage(
            ConfirmConsumedLostPushMessageRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_CONFIRM_CONSUMED_LOST_PUSH_MESSAGE,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }
}