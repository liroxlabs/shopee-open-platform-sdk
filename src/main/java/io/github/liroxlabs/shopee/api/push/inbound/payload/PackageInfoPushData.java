package io.github.liroxlabs.shopee.api.push.inbound.payload;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Inbound push payload for {@code package_info_push}
 * (mechanism code {@code 47}, Order Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/44">push-mechanism/44</a>.
 * Reports changed package fields as an old/new snapshot; only the fields
 * listed in {@link #changedFields} differ between the two. The doc sample is
 * truncated in the source documentation; fields follow the Push Parameters
 * table (test fixtures are synthetic).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PackageInfoPushData {

    /** Order number. */
    private String orderSn;

    /** Shopee package number. */
    private String packageNumber;

    /** Names of the changed fields, e.g. ["ship_by_date"]. */
    private List<String> changedFields;

    /** Package info snapshot before the change. */
    private PackageInfo old;

    /** Package info snapshot after the change (JSON key is literally {@code "new"}). */
    @JsonProperty("new")
    private PackageInfo newInfo;

    /** Change time in epoch seconds. */
    private Long updateTime;

    /** One package info snapshot (before/after). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PackageInfo {

        public PackageInfo() {
        }

        /** Logistics channel id. */
        private Long logisticsChannelId;

        /** Ship-by date in epoch seconds. */
        private Long shipByDate;

        /** Return code when applicable. */
        private String returnCode;

        /** Pickup time in epoch seconds. */
        private Long pickupTime;
    }
}