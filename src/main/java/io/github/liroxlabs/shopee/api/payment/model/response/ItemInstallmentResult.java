package io.github.liroxlabs.shopee.api.payment.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Shared response of {@code v2.payment.set_item_installment_status} and
 * {@code v2.payment.get_item_installment_status} (both
 * {@code POST /api/v2/payment/*}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ItemInstallmentResult {

    /** The installment status of the requested items. */
    private List<ItemInstallmentEntry> itemInstallmentList;

    /**
     * The Plan Ahora participation of the requested items (local AR
     * sellers only).
     */
    private List<ItemPlanAhoraEntry> itemPlanAhoraList;

    /** One item installment entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemInstallmentEntry {

        /** The unique item id. */
        private Long itemId;

        /**
         * The tenures the item supports for installment; an empty list
         * means installment is closed.
         */
        private List<Integer> tenureList;

        /** [Partial success] The error code of the item. */
        private String failError;

        /** [Partial success] The error message of the item. */
        private String failMessage;
    }

    /** One Plan Ahora participation entry (AR only). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemPlanAhoraEntry {

        /** The unique item id. */
        private Long itemId;

        /**
         * Whether the item participates in Plan Ahora.
         * Note: the doc response tree spells the key
         * {@code participate_plan_ahor} (missing the trailing "a" of the
         * request key); the doc tree wins.
         */
        private Boolean participatePlanAhor;
    }
}