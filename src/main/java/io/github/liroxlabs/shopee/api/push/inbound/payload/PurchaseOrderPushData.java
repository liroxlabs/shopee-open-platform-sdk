package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Inbound push payload for {@code purchase_order_Push} (mechanism code
 * {@code 20}, Consignment Service Push — the capital P in the topic name is
 * the platform's own spelling).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/24">push-mechanism/24</a>.
 * Notifies purchase order status updates. The doc sample is truncated in the
 * source documentation; fields follow the Push Parameters table (test
 * fixtures are synthetic).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PurchaseOrderPushData {

    /** Purchase order id. */
    private String purchaseOrderId;

    /** Purchase order status, e.g. "PoStatusPendingSupplierConfirmation". */
    private String purchaseOrderStatus;

    /** Purchase reason, e.g. "FirstPurchase". */
    private String purchaseReason;

    /** Function tags, e.g. "JIT", "Urgent". */
    private List<String> purchaseFunctionTagList;

    /** Creation time in epoch seconds. */
    private Long createTime;
}