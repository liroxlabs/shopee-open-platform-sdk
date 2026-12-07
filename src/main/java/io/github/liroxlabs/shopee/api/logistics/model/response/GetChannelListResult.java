package io.github.liroxlabs.shopee.api.logistics.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.get_channel_list}
 * ({@code GET /api/v2/logistics/get_channel_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetChannelListResult {

    /** The list of logistics channels. */
    private List<LogisticsChannelEntry> logisticsChannelList;

    /** One logistics channel. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class LogisticsChannelEntry {

        /** The identity of the logistics channel. */
        private Long logisticsChannelId;

        /** The name of the logistics channel. */
        private String logisticsChannelName;

        /** Whether the channel supports COD. */
        private Boolean codEnabled;

        /** Whether the channel is enabled at shop level. */
        private Boolean enabled;

        /**
         * Fee type: SIZE_SELECTION, SIZE_INPUT, FIXED_DEFAULT_PRICE or
         * CUSTOM_PRICE.
         */
        private String feeType;

        /** Sizes (only for fee_type = SIZE_SELECTION). */
        private List<SizeEntry> sizeList;

        /** The weight limit of the channel. */
        private WeightLimitEntry weightLimit;

        /** The dimension limit of the channel. */
        private ItemMaxDimensionEntry itemMaxDimension;

        /** The volume limit of the channel. */
        private VolumeLimitEntry volumeLimit;

        /** For checkout channels: the corresponding fulfillment channels. */
        private String logisticsDescription;

        /** Whether the channel is force enabled (seller cannot close). */
        private Boolean forceEnable;

        /**
         * Parent logistics channel id; 0 = the channel is a checkout
         * (masked) channel.
         */
        private Long maskChannelId;

        /** Whether the channel is blocked from seller cover shipping fee. */
        private Boolean blockSellerCoverShippingFee;

        /** Whether the channel supports cross-border shipping. */
        private Boolean supportCrossBorder;

        /** Whether the seller has set a Seller logistics configuration. */
        private Boolean sellerLogisticHasConfiguration;

        /** The capability of the channel. */
        private LogisticsCapabilityEntry logisticsCapability;

        /** Whether the channel supports pre-printing the AWB. */
        private Boolean preprint;

        /**
         * Delivery service type, e.g. instant, regular, self_pickup,
         * instant_prio, shop_collection.
         */
        private String serviceTypeIdentifier;

        /** The Auto Call Driver setting of the channel. */
        private AutoCallDriverSettingEntry autoCallDriverSetting;

        /** Whether the channel supports pausing. */
        private Boolean supportPause;

        /** One size of a SIZE_SELECTION channel. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class SizeEntry {

            private String sizeId;

            private String name;

            /** The pre-defined shipping fee of the size. */
            private Double defaultPrice;
        }

        /** The weight limit. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class WeightLimitEntry {

            /** Max item weight (0/null = no limit). */
            private Double itemMaxWeight;

            /** Min item weight (0/null = no limit). */
            private Double itemMinWeight;
        }

        /** The max dimension limit. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class ItemMaxDimensionEntry {

            private Double height;

            private Double width;

            private Double length;

            private String unit;

            private Double dimensionSum;
        }

        /** The volume limit. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class VolumeLimitEntry {

            /** Max item volume (0/null = no limit). */
            private Double itemMaxVolume;

            /** Min item volume (0/null = no limit). */
            private Double itemMinVolume;
        }

        /** The capability of one channel. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class LogisticsCapabilityEntry {

            /** Whether it is a Seller logistics channel. */
            private Boolean sellerLogistics;
        }

        /** The Auto Call Driver setting. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class AutoCallDriverSettingEntry {

            /** Whether the channel is eligible for Auto Call Driver. */
            private Boolean autoCallDriverEligible;

            /** Whether Auto Call Driver is currently enabled. */
            private Boolean autoCallDriverEnabled;

            /** The current valid preparation time (minutes). */
            private Integer preparationTime;
        }
    }
}