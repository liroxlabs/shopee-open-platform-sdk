package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.check_polygon_update_status}
 * ({@code POST /api/v2/logistics/check_polygon_update_status}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CheckPolygonUpdateStatusRequest {

    /** The task id returned by upload_serviceable_polygon. */
    private String taskId;

    private CheckPolygonUpdateStatusRequest(String taskId) {
        this.taskId = taskId;
        validate();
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
}