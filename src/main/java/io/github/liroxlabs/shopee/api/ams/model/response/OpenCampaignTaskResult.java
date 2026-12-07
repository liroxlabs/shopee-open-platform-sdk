package io.github.liroxlabs.shopee.api.ams.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of the open campaign "all products" batch operations
 * ({@code v2.ams.add_all_products_to_open_campaign},
 * {@code v2.ams.edit_all_products_open_campaign_setting} and
 * {@code v2.ams.remove_all_products_open_campaign_setting}): a task handle
 * to poll with {@code v2.ams.get_open_campaign_batch_task_result}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class OpenCampaignTaskResult {

    /**
     * Task type, e.g. {@code batch_add_open_campaigns},
     * {@code batch_update_open_campaigns},
     * {@code batch_remove_open_campaigns}.
     */
    private String taskType;

    /** Task id, used to query the task progress. */
    private String taskId;
}