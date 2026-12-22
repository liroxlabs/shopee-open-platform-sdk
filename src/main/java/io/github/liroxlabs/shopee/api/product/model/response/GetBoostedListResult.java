package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.get_boosted_list}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBoostedListResult {

    private List<ItemEntry> itemList;

    /** One boosted item entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemEntry {

        private Long itemId;

        /** Seconds until the boost can be applied again (0 = ready). */
        private Long coolDownSecond;
    }
}