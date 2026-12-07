package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.check_polygon_update_status}
 * ({@code POST /api/v2/logistics/check_polygon_update_status}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CheckPolygonUpdateStatusRequest {

    /** The task id returned by upload_serviceable_polygon. */
    private String taskId;

    private CheckPolygonUpdateStatusRequest(Builder b) {
        this.taskId = b.taskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when the task id is missing
     */
    public void validate() {
        if (taskId == null || taskId.isEmpty()) {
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

        public CheckPolygonUpdateStatusRequest build() {
            CheckPolygonUpdateStatusRequest request = new CheckPolygonUpdateStatusRequest(this);
            request.validate();
            return request;
        }
    }
}