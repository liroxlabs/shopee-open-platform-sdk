package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.*;

/**
 * One vehicle of {@code v2.product.get_all_vehicle_list} and
 * {@code v2.product.get_vehicle_list_by_compatibility_detail}
 * (brand / model / year / version chain).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleEntry {

    /** ID of the brand. */
    private Long brandId;

    /** Name of the brand. */
    private String brandName;

    /** ID of the model. */
    private Long modelId;

    /** Name of the model. */
    private String modelName;

    /** ID of the year. */
    private Long yearId;

    /** Name of the year. */
    private String yearName;

    /** ID of the version. */
    private Long versionId;

    /** Name of the version. */
    private String versionName;
}