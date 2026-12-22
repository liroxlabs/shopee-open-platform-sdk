package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.order.get_order_detail}
 * ({@code GET /api/v2/order/get_order_detail}).
 *
 * <p>Shopee limitations enforced by {@link #validate()} (called from
 * {@link Builder#build()}):
 * <ul>
 *   <li>{@code order_sn_list} required, at most 50 comma separated ids</li>
 * </ul>
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class GetOrderDetailRequest {

    private final String orderSnList;
    private final Boolean requestOrderStatusPending;
    private final String responseOptionalFields;

    private GetOrderDetailRequest(
            final String orderSnList,
            final Boolean requestOrderStatusPending,
            final String responseOptionalFields) {
        this.orderSnList = orderSnList;
        this.requestOrderStatusPending = requestOrderStatusPending;
        this.responseOptionalFields = responseOptionalFields;
        validate();
    }

    /** Serializes non-null fields to snake_case query parameters. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("order_sn_list", orderSnList);
        if (requestOrderStatusPending != null) {
            m.put("request_order_status_pending", String.valueOf(requestOrderStatusPending));
        }
        if (responseOptionalFields != null && !responseOptionalFields.isEmpty()) {
            m.put("response_optional_fields", responseOptionalFields);
        }
        return m;
    }

    /** Validates the required fields. */
    public void validate() {
        IdListParam.validate("orderSnList", orderSnList, 50);
    }
}