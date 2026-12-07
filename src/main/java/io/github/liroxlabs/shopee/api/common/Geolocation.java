package io.github.liroxlabs.shopee.api.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Geolocation info of a recipient address.
 * Only available for {@code logistics_channel_id} 90026.
 * @author lizhibao
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Geolocation {

    /** Latitude. */
    private Double latitude;

    /** Longitude. */
    private Double longitude;
}