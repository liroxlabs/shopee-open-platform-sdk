package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.upload_serviceable_polygon}
 * ({@code POST /api/v2/logistics/upload_serviceable_polygon}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UploadServiceablePolygonResult {

    /**
     * The task id; poll it via check_polygon_update_status to see if the
     * upload job finished.
     */
    private String taskId;
}