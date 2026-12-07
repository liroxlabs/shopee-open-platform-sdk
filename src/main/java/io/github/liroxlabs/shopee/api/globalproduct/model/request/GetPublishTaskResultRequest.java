package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.get_publish_task_result}: query
 * the result of a publish task.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPublishTaskResultRequest {

    /** Id of publish task (required). */
    private Long publishTaskId;

    private GetPublishTaskResultRequest(Builder b) {
        this.publishTaskId = b.publishTaskId;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long publishTaskId;

        public Builder publishTaskId(Long publishTaskId) {
            this.publishTaskId = publishTaskId;
            return this;
        }

        public GetPublishTaskResultRequest build() {
            GetPublishTaskResultRequest request =
                    new GetPublishTaskResultRequest(this);
            request.validate();
            return request;
        }
    }
}