package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.update_channel}
 * ({@code POST /api/v2/logistics/update_channel}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateChannelRequest {

    /** The identity of the logistics channel. */
    private Long logisticsChannelId;

    /** Whether to enable this logistics channel. */
    private Boolean enabled;

    /**
     * Whether to enable COD for this channel (only COD supported
     * channels are applicable).
     */
    private Boolean codEnabled;

    /** The Auto Call Driver setting. */
    private AutoCallDriverSettingEntry autoCallDriverSetting;

    private UpdateChannelRequest(
            Long logisticsChannelId,
            Boolean enabled,
            Boolean codEnabled,
            AutoCallDriverSettingEntry autoCallDriverSetting) {
        this.logisticsChannelId = logisticsChannelId;
        this.enabled = enabled;
        this.codEnabled = codEnabled;
        this.autoCallDriverSetting = autoCallDriverSetting;
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (logisticsChannelId == null) {
            throw new IllegalArgumentException("logisticsChannelId is required");
        }
        if (enabled == null) {
            throw new IllegalArgumentException("enabled is required");
        }
        if (codEnabled == null) {
            throw new IllegalArgumentException("codEnabled is required");
        }
        if (autoCallDriverSetting == null) {
            throw new IllegalArgumentException("autoCallDriverSetting is required");
        }
        autoCallDriverSetting.validate();
    }

    /** The Auto Call Driver setting of the channel. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AutoCallDriverSettingEntry {

        /** Whether to enable Auto Call Driver for this channel. */
        private Boolean autoCallDriverEnabled;

        /**
         * Preparation time in minutes (required when
         * autoCallDriverEnabled = true).
         */
        private Integer preparationTime;

        /**
         * @throws IllegalArgumentException when the enabled flag is missing
         */
        public void validate() {
            if (autoCallDriverEnabled == null) {
                throw new IllegalArgumentException("autoCallDriverSetting.autoCallDriverEnabled is required");
            }
        }
    }
}