package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * BCRS container settings of a model (used by add_model / update_model).
 * An omitted entry means "keep current / no BCRS data".
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BcrsSettingEntry {

    /** Container units in one sales pack of the model. */
    private List<BcrsContainerUnitEntry> containerUnitList;

    /** One container unit in a sales pack. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BcrsContainerUnitEntry {

        /** Number of containers of this volume in one sales pack (non-negative). */
        private Integer quantityPerPack;

        /** Volume of each beverage container in ml (non-negative). */
        private Integer volume;
    }

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (containerUnitList == null || containerUnitList.isEmpty()) {
            throw new IllegalArgumentException("containerUnitList must not be empty");
        }
        for (BcrsContainerUnitEntry unit : containerUnitList) {
            if (unit == null) {
                throw new IllegalArgumentException("containerUnitList must not contain null entries");
            }
            if (unit.getQuantityPerPack() == null || unit.getQuantityPerPack() < 0) {
                throw new IllegalArgumentException("quantityPerPack must be a non-negative integer");
            }
            if (unit.getVolume() == null || unit.getVolume() < 0) {
                throw new IllegalArgumentException("volume must be a non-negative integer");
            }
        }
    }
}