package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import io.github.liroxlabs.shopee.api.product.enums.ItemStatus;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.get_item_violation_info}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemViolationInfoResult {

    private List<ItemViolationEntry> itemList;

    /** Violation info of one item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemViolationEntry {

        private Long itemId;

        private String itemName;

        private ItemStatus itemStatus;

        /** True means the item's search ranking is lowered. */
        private Boolean deboost;

        private List<ViolationDetail> itemStatusDetails;

        private List<ViolationDetail> deboostDetails;

        private String failError;

        private String failMessage;
    }

    /** One violation detail. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ViolationDetail {

        /** E.g. "Prohibited Listing", "Counterfeit and IP Infringement". */
        private String violationType;

        private String violationReason;

        private String suggestion;

        /** Action required deadline (unix seconds); empty if no deadline. */
        private Long fixDeadlineTime;

        /** Latest update time (unix seconds). */
        private Long updateTime;

        /** Only present in deboost_details. */
        private List<SuggestedCategory> suggestedCategory;

        /** One Shopee suggested category. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class SuggestedCategory {
            private Long categoryId;
            private String categoryName;
        }
    }
}