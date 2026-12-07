package io.github.liroxlabs.shopee.api.logistics.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.update_channel}
 * ({@code POST /api/v2/logistics/update_channel}).
 *
 * <p>NOTE: the doc's parameter tree spells the updated-channels key as
 * {@code updated_channels}, but the official response sample uses
 * {@code update_channels}; this SDK follows the sample.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateChannelResult {

    /** Shopee's unique identifier of the shop. */
    private Long shopId;

    /** Whether the logistics channel is enabled. */
    private Boolean enabled;

    /** Whether COD is enabled for the channel. */
    private Boolean codEnabled;

    /** The identity of the logistics channel. */
    private Long logisticsChannelId;

    /** Whether the shop uses multi-warehouse. */
    private Boolean isMultiWarehouse;

    /** The channels updated by the operation (incl. dependent channels). */
    private List<UpdatedChannelEntry> updateChannels;

    /** The Auto Call Driver setting of the channel. */
    private AutoCallDriverSettingEntry autoCallDriverSetting;

    /** One updated channel. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class UpdatedChannelEntry {

        /** Logistics channel id. */
        private Long channelId;

        /** Logistics channel display name. */
        private String channelDisplayName;

        /** The unsupported warehouses. */
        private List<UnsupportedWarehouseEntry> unsupportWarehouse;
    }

    /** One unsupported warehouse. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class UnsupportedWarehouseEntry {

        private Long warehouseId;

        private String warehouseName;
    }

    /** The Auto Call Driver setting. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AutoCallDriverSettingEntry {

        /** Whether Auto Call Driver is currently enabled. */
        private Boolean autoCallDriverEnabled;

        /** The current valid preparation time (minutes). */
        private Integer preparationTime;
    }
}