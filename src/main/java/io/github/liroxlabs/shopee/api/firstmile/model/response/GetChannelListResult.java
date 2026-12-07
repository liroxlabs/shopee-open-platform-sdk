package io.github.liroxlabs.shopee.api.firstmile.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.first_mile.get_channel_list}: the first-mile
 * logistics channels of a region.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetChannelListResult {

    /** The logistics channels. */
    private List<ChannelEntry> logisticsChannelList;

    public GetChannelListResult() {
    }

    /** One first-mile logistics channel. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ChannelEntry {

        /** The identity of the logistic channel. */
        private Integer logisticsChannelId;

        /** The name of the logistic channel. */
        private String logisticsChannelName;

        /** The shipment method (pickup / dropoff / self_deliver). */
        private String shipmentMethod;

        public ChannelEntry() {
        }
    }
}