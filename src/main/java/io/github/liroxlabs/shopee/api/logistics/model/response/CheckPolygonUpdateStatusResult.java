package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.check_polygon_update_status}
 * ({@code POST /api/v2/logistics/check_polygon_update_status}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CheckPolygonUpdateStatusResult {

    /**
     * The upload status: 0 = task completed, 1 = task in progress
     * (other values as documented).
     */
    private Integer status;

    /** Details of the upload status. */
    private String message;
}