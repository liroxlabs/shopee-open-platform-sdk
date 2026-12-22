package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * One package of the {@code package_list} parameter shared by
 * {@code v2.logistics.get_mass_shipping_parameter},
 * {@code v2.logistics.mass_ship_order} and
 * {@code v2.logistics.get_mass_tracking_number}.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PackageNumberEntry {

    /**
     * Shopee's unique identifier for the package under an order. Do not
     * fill an empty string when there is no package number.
     */
    private String packageNumber;

    public PackageNumberEntry(String packageNumber) {
        this.packageNumber = packageNumber;
    }

    public static List<PackageNumberEntry> of(String... packageNumbers) {
        List<PackageNumberEntry> list = new ArrayList<PackageNumberEntry>();
        for (String n : packageNumbers) {
            list.add(new PackageNumberEntry(n));
        }
        return list;
    }
}