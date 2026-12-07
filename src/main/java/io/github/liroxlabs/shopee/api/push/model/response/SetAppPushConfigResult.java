package io.github.liroxlabs.shopee.api.push.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.push.set_app_push_config}
 * ({@code POST /api/v2/push/set_app_push_config}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SetAppPushConfigResult {

    /** Whether the configuration was set successfully (e.g. "success"). */
    private String result;
}