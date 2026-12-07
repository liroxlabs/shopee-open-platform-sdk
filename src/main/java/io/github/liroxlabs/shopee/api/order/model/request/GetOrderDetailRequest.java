package io.github.liroxlabs.shopee.api.order.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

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
@Getter
@ToString
@EqualsAndHashCode
public final class GetOrderDetailRequest {

    private final String orderSnList;
    private final Boolean requestOrderStatusPending;
    private final String responseOptionalFields;

    private GetOrderDetailRequest(Builder b) {
        this.orderSnList = b.orderSnList;
        this.requestOrderStatusPending = b.requestOrderStatusPending;
        this.responseOptionalFields = b.responseOptionalFields;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private String orderSnList;
        private Boolean requestOrderStatusPending;
        private String responseOptionalFields;

        /**
         * Required: the set of order_sn, English comma separated, max 50.
         * E.g. {@code "201214JAJXU6G7,201214JASXYXY6"}.
         */
        public Builder orderSnList(String orderSnList) {
            this.orderSnList = orderSnList;
            return this;
        }

        /**
         * Optional: migration compatibility flag. When true the API also
         * supports the PENDING status and returns {@code pending_terms}.
         */
        public Builder requestOrderStatusPending(Boolean requestOrderStatusPending) {
            this.requestOrderStatusPending = requestOrderStatusPending;
            return this;
        }

        /**
         * Optional: response fields to include, English comma separated, e.g.
         * {@code "total_amount,item_list"}. Available values include:
         * buyer_user_id, buyer_username, estimated_shipping_fee,
         * recipient_address, actual_shipping_fee, goods_to_declare, note,
         * note_update_time, item_list, pay_time, dropshipper, dropshipper_phone,
         * split_up, buyer_cancel_reason, cancel_by, cancel_reason,
         * actual_shipping_fee_confirmed, buyer_cpf_id, fulfillment_flag,
         * pickup_done_time, package_list, shipping_carrier, payment_method,
         * total_amount, invoice_data, order_chargeable_weight_gram,
         * return_request_due_date, edt, payment_info, international_label.
         * An object field pulls in all of its children automatically.
         */
        public Builder responseOptionalFields(String responseOptionalFields) {
            this.responseOptionalFields = responseOptionalFields;
            return this;
        }

        public GetOrderDetailRequest build() {
            GetOrderDetailRequest request = new GetOrderDetailRequest(this);
            request.validate();
            return request;
        }
    }
}