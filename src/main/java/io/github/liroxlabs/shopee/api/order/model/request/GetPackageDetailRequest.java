package io.github.liroxlabs.shopee.api.order.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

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
@Getter
@ToString
@EqualsAndHashCode
public final class GetPackageDetailRequest {

    private final String packageNumberList;

    private GetPackageDetailRequest(Builder b) {
        this.packageNumberList = b.packageNumberList;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private String packageNumberList;

        /**
         * Required: the set of package_number, English comma separated, max 50.
         * E.g. {@code "OFG1156498731071468,OFG199593509207187"}.
         */
        public Builder packageNumberList(String packageNumberList) {
            this.packageNumberList = packageNumberList;
            return this;
        }

        public GetPackageDetailRequest build() {
            GetPackageDetailRequest request = new GetPackageDetailRequest(this);
            request.validate();
            return request;
        }
    }
}