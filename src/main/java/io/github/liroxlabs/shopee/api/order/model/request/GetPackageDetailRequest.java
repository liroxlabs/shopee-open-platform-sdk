package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.order.get_package_detail}
 * ({@code GET /api/v2/order/get_package_detail}).
 *
 * <p>Shopee limitations enforced by {@link #validate()} (called from
 * {@link Builder#build()}):
 * <ul>
 *   <li>{@code package_number_list} required, at most 50 comma separated ids</li>
 * </ul>
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class GetPackageDetailRequest {

    private final String packageNumberList;

    private GetPackageDetailRequest(final String packageNumberList) {
        this.packageNumberList = packageNumberList;
        validate();
    }

    /** Serializes non-null fields to snake_case query parameters. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("package_number_list", packageNumberList);
        return m;
    }

    /** Validates the required fields. */
    public void validate() {
        IdListParam.validate("packageNumberList", packageNumberList, 50);
    }
}