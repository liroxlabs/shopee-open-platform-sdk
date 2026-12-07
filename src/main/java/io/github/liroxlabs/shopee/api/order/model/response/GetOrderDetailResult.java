package io.github.liroxlabs.shopee.api.order.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.order.get_order_detail} (the {@code response} object).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetOrderDetailResult {

    /** The list of orders (one entry per requested order_sn that was found). */
    private List<OrderDetail> orderList;
}