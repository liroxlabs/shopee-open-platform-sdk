package io.github.liroxlabs.shopee.api.ams.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ams.get_open_campaign_batch_task_result}: the
 * progress of an open campaign batch task.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class OpenCampaignBatchTaskResult {

    /** Task status: Doing, Done or Fail. */
    private String status;

    /** Progress rate; 80 means 80%. */
    private Integer progressRate;

    /**
     * Error message when the task failed; empty otherwise. The detailed
     * error of each product is not returned here.
     */
    private String failReason;
}