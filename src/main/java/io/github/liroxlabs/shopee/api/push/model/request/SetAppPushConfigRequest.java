package io.github.liroxlabs.shopee.api.push.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.push.set_app_push_config}
 * ({@code POST /api/v2/push/set_app_push_config}).
 *
 * <p>All four fields are required by the API contract; empty lists are
 * accepted (they mean "nothing to turn on/off/blocked").
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SetAppPushConfigRequest {

    /** Maximum number of shop ids that may be blocked in one call. */
    public static final int MAX_BLOCKED_SHOP_COUNT = 500;

    /** The callback url of the push mechanism (where Shopee sends pushes). */
    private String callbackUrl;

    /** Push config ids to turn on (e.g. 1 = shop authorization). */
    private List<Integer> setPushConfigOn;

    /** Push config ids to turn off. */
    private List<Integer> setPushConfigOff;

    /** Shops that must not receive any push message. */
    private List<Long> blockedShopIdList;

    private SetAppPushConfigRequest(Builder b) {
        this.callbackUrl = b.callbackUrl;
        this.setPushConfigOn = b.setPushConfigOn;
        this.setPushConfigOff = b.setPushConfigOff;
        this.blockedShopIdList = b.blockedShopIdList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("callback_url", callbackUrl);
        m.put("set_push_config_on", setPushConfigOn);
        m.put("set_push_config_off", setPushConfigOff);
        m.put("blocked_shop_id_list", blockedShopIdList);
        return m;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing or
     *                                  the blocked list exceeds 500 shops
     */
    public void validate() {
        if (callbackUrl == null || callbackUrl.trim().isEmpty()) {
            throw new IllegalArgumentException("callbackUrl is required");
        }
        if (setPushConfigOn == null) {
            throw new IllegalArgumentException("setPushConfigOn is required");
        }
        if (setPushConfigOff == null) {
            throw new IllegalArgumentException("setPushConfigOff is required");
        }
        if (blockedShopIdList == null) {
            throw new IllegalArgumentException("blockedShopIdList is required");
        }
        if (blockedShopIdList.size() > MAX_BLOCKED_SHOP_COUNT) {
            throw new IllegalArgumentException(
                    "blockedShopIdList supports at most " + MAX_BLOCKED_SHOP_COUNT + " shops");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String callbackUrl;
        private List<Integer> setPushConfigOn;
        private List<Integer> setPushConfigOff;
        private List<Long> blockedShopIdList;

        public Builder callbackUrl(String callbackUrl) {
            this.callbackUrl = callbackUrl;
            return this;
        }

        public Builder setPushConfigOn(List<Integer> setPushConfigOn) {
            this.setPushConfigOn = setPushConfigOn;
            return this;
        }

        public Builder setPushConfigOff(List<Integer> setPushConfigOff) {
            this.setPushConfigOff = setPushConfigOff;
            return this;
        }

        public Builder blockedShopIdList(List<Long> blockedShopIdList) {
            this.blockedShopIdList = blockedShopIdList;
            return this;
        }

        public SetAppPushConfigRequest build() {
            SetAppPushConfigRequest request = new SetAppPushConfigRequest(this);
            request.validate();
            return request;
        }
    }
}