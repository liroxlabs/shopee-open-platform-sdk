package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.global_product.create_publish_task}: the id of
 * the created publish task.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CreatePublishTaskResult {

    /** The id of publish task. */
    private Long publishTaskId;
}