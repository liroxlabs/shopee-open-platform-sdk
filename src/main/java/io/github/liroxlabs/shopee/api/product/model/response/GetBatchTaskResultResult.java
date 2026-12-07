package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.get_batch_task_result}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBatchTaskResultResult {

    /** 1 = ongoing, 2 = finished. */
    private Integer publishStatus;

    private List<TaskRecordEntry> successList;

    private List<TaskFailedEntry> failedList;

    /** One success record. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TaskRecordEntry {
        private Long shopId;
        private Long itemId;
        private Long modelId;
    }

    /** One failed record. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TaskFailedEntry {
        private Long shopId;
        private Long itemId;
        private Long modelId;
        private String failedReason;
    }
}