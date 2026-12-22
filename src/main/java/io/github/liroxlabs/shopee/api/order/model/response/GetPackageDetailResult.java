package io.github.liroxlabs.shopee.api.order.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.order.get_package_detail} (the {@code response} object).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPackageDetailResult {

    /** The list of packages (one entry per requested package_number that was found). */
    private List<PackageDetail> packageList;
}