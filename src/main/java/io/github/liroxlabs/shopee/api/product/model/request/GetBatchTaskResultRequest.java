package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_batch_task_result}
 * ({@code GET /api/v2/product/get_batch_task_result}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetBatchTaskResultRequest {

    /** Task type: 1 = price, 2 = stock, 3 = publish outlet, 4 = add item. */
    public enum TaskType {
        PRICE(1),
        STOCK(2),
        PUBLISH_OUTLET(3),
        ADD_ITEM(4);

        private final int code;

        TaskType(int code) {
            this.code = code;
        }

        public int code() {
            return code;
        }
    }

    private final TaskType taskType;
    private final long taskId;

    private GetBatchTaskResultRequest(Builder b) {
        this.taskType = b.taskType;
        this.taskId = b.taskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("task_type", String.valueOf(taskType.code()));
        m.put("task_id", String.valueOf(taskId));
        return m;
    }

    public void validate() {
        if (taskType == null) {
            throw new IllegalArgumentException("taskType is required");
        }
        if (taskId <= 0) {
            throw new IllegalArgumentException("taskId is required");
        }
    }

    public static final class Builder {

        private TaskType taskType;
        private long taskId;

        /** Required: the task type. */
        public Builder taskType(TaskType taskType) {
            this.taskType = taskType;
            return this;
        }

        /** Required: the task id to query. */
        public Builder taskId(long taskId) {
            this.taskId = taskId;
            return this;
        }

        public GetBatchTaskResultRequest build() {
            GetBatchTaskResultRequest request = new GetBatchTaskResultRequest(this);
            request.validate();
            return request;
        }
    }
}