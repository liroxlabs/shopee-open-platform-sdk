package io.github.liroxlabs.shopee.api.firstmile.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.first_mile.get_courier_delivery_channel_list}: the
 * courier delivery logistics products and their available couriers.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCourierDeliveryChannelListResult {

    /** The logistics products with their couriers. */
    private List<ChannelEntry> logisticsChannelList;

    public GetCourierDeliveryChannelListResult() {
    }

    /** One logistics product (1010003 = kuaidi100 to C, 1010004 = kuaidi100 prepaid MP). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ChannelEntry {

        /** The identity of the logistics product. */
        private Long logisticsProductId;

        /** The name of the logistics product. */
        private String logisticsProductName;

        /** The couriers available for this product. */
        private List<CourierEntry> courierList;

        public ChannelEntry() {
        }

        /** One courier service. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class CourierEntry {

            /** The name of the courier. */
            private String courierName;

            /** The identity of the courier service. */
            private String courierServiceId;

            /** The name of the courier service. */
            private String courierServiceName;

            /** The code of the courier. */
            private String courierCode;

            public CourierEntry() {
            }
        }
    }
}