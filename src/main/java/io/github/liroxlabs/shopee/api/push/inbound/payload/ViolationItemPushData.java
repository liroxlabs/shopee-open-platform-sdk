package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Inbound push payload for {@code violation_item_push}
 * (mechanism code {@code 16}, Product Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/18">push-mechanism/18</a>.
 * Reports item violations (banned / deboosted) with details and fix deadlines.
 * Fields follow the Push Parameters table; the doc sample is truncated in the
 * source documentation, so values in tests are synthetic.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ViolationItemPushData {

    /** Item id. */
    private Long itemId;

    /** Item name. */
    private String itemName;

    /** Item status, e.g. "BANNED", "DEBOST". */
    private String itemStatus;

    /** Whether the item was deboosted. */
    private Boolean deboost;

    /** Violation details that affect the item status. */
    private List<ItemStatusDetail> itemStatusDetails;

    /** Deboost details with suggested fixes. */
    private List<DeboostDetail> deboostDetails;

    /** One item-status violation detail. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemStatusDetail {

        public ItemStatusDetail() {
        }

        /** Violation type, e.g. "Prohibited Listing". */
        private String violationType;

        /** Violation reason. */
        private String violationReason;

        /** Suggested fix. */
        private String suggestion;

        /** Fix deadline in epoch seconds. */
        private Long fixDeadlineTime;

        /** Detail update time in epoch seconds. */
        private Long updateTime;
    }

    /** One deboost detail. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DeboostDetail {

        public DeboostDetail() {
        }

        /** Violation type. */
        private String violationType;

        /** Violation reason, e.g. "Wrong Category". */
        private String violationReason;

        /** Suggested fix. */
        private String suggestion;

        /** Suggested categories to move the item to. */
        private List<SuggestedCategory> suggestedCategory;

        /** Fix deadline in epoch seconds. */
        private Long fixDeadlineTime;

        /** Detail update time in epoch seconds. */
        private Long updateTime;
    }

    /** A suggested category. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SuggestedCategory {

        public SuggestedCategory() {
        }

        /** Category id. */
        private Long categoryId;

        /** Category name. */
        private String categoryName;
    }
}