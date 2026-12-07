package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of the asynchronous batch endpoints
 * ({@code batch_update_outlet_price}, {@code batch_update_outlet_stock},
 * {@code batch_publish_item_to_outlet_shop},
 * {@code publish_item_to_outlet_shop}, {@code batch_add_item}).
 * The task progress can be fetched via
 * {@code v2.product.get_batch_task_result}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BatchTaskIdResult {

    /** Task id of the submitted batch task. */
    private Long taskId;
}