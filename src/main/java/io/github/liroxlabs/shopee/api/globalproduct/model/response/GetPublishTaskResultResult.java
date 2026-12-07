package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.global_product.get_publish_task_result}: the
 * outcome of a publish task.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPublishTaskResultResult {

    /** Status of publish task, e.g. "success" / "failed". */
    private String publishStatus;

    /** Published result (when the task succeeded). */
    private SuccessEntry success;

    /** Failed reason (when the task failed). */
    private FailedEntry failed;

    /** The published item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SuccessEntry {

        /** The region of published item. */
        private String region;

        /** The shop id of published item. */
        private String shopId;

        /** The id of published item. */
        private String itemId;

        public SuccessEntry() {
        }
    }

    /** The failure detail. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class FailedEntry {

        /** Failed reason. */
        private String failedReason;

        public FailedEntry() {
        }
    }
}