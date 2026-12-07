package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.update_channel}
 * ({@code POST /api/v2/logistics/update_channel}).
 */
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

    private UpdateChannelRequest(Builder b) {
        this.logisticsChannelId = b.logisticsChannelId;
        this.enabled = b.enabled;
        this.codEnabled = b.codEnabled;
        this.autoCallDriverSetting = b.autoCallDriverSetting;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long logisticsChannelId;
        private Boolean enabled;
        private Boolean codEnabled;
        private AutoCallDriverSettingEntry autoCallDriverSetting;

        public Builder logisticsChannelId(Long logisticsChannelId) {
            this.logisticsChannelId = logisticsChannelId;
            return this;
        }

        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        public Builder codEnabled(Boolean codEnabled) {
            this.codEnabled = codEnabled;
            return this;
        }

        public Builder autoCallDriverSetting(AutoCallDriverSettingEntry autoCallDriverSetting) {
            this.autoCallDriverSetting = autoCallDriverSetting;
            return this;
        }

        public UpdateChannelRequest build() {
            UpdateChannelRequest request = new UpdateChannelRequest(this);
            request.validate();
            return request;
        }
    }
}