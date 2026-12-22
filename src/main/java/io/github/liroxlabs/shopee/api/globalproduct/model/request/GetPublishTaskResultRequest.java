package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.global_product.get_publish_task_result}: query
 * the result of a publish task.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPublishTaskResultRequest {

    /** Id of publish task (required). */
    private Long publishTaskId;

    private GetPublishTaskResultRequest(Long publishTaskId) {
        this.publishTaskId = publishTaskId;
        validate();
    }

    /** Query parameters of the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("publish_task_id", String.valueOf(publishTaskId));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (publishTaskId == null) {
            throw new IllegalArgumentException("publishTaskId is required");
        }
    }
}