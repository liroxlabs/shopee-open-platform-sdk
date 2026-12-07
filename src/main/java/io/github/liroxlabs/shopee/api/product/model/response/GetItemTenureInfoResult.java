package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.get_item_tenure_info}.
 *
 * <p>The doc sample returns {@code tenure_setting} and {@code metadata}
 * as objects (the parameter tree says arrays); objects are modelled here.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemTenureInfoResult {

    private TenureSetting tenureSetting;

    private TenureMetadata metadata;

    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TenureSetting {

        /** Whether the item currently has tenure enabled. */
        private Boolean toggleStatus;

        /** Current tenure of the item (months). */
        private Integer tenureKey;
    }

    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TenureMetadata {

        /** Shop-level: whether the item can change tenure. */
        private Boolean allowItemManagement;

        /** Shop-level: tenures the item may be set to. */
        private List<Integer> ssplPossibleTenures;

        /** Whether the item's tenure can be changed. */
        private Boolean canChangeTenures;
    }
}