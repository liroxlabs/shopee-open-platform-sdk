package io.github.liroxlabs.shopee.api.ams.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.ams.get_open_campaign_batch_task_result}: query the
 * progress of an open campaign batch task.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetOpenCampaignBatchTaskResultRequest {

    /** Task id from the batch operation, used to query task progress. */
    private String taskId;

    private GetOpenCampaignBatchTaskResultRequest(String taskId) {
        this.taskId = taskId;
        validate();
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
}