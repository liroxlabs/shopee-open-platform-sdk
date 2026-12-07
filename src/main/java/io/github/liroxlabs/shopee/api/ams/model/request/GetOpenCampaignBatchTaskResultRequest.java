package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ams.get_open_campaign_batch_task_result}: query the
 * progress of an open campaign batch task.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetOpenCampaignBatchTaskResultRequest {

    /** Task id from the batch operation, used to query task progress. */
    private String taskId;

    private GetOpenCampaignBatchTaskResultRequest(Builder b) {
        this.taskId = b.taskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("task_id", taskId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (taskId == null || taskId.trim().isEmpty()) {
            throw new IllegalArgumentException("taskId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String taskId;

        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        public GetOpenCampaignBatchTaskResultRequest build() {
            GetOpenCampaignBatchTaskResultRequest request =
                    new GetOpenCampaignBatchTaskResultRequest(this);
            request.validate();
            return request;
        }
    }
}