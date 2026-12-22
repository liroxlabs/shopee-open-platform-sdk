package io.github.liroxlabs.shopee.api.push.inbound.payload;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Inbound push payload for {@code reserved_stock_change_push}
 * (mechanism code {@code 8}, Product Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/5">push-mechanism/5</a>.
 * Notifies that stock reserved by a promotion changed; the changed fields and
 * their old/new values are listed in {@link #changedValues}.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ReservedStockChangePushData {

    /** Shop id. */
    private Long shopId;

    /** Item id. */
    private Long itemId;

    /** Variation id. */
    private Long variationId;

    /** The changed fields with old/new values. */
    private List<ChangedValue> changedValues;

    /** Promotion type the stock belongs to, e.g. "flash_sale". */
    private String promotionType;

    /** Promotion id the stock belongs to. */
    private Long promotionId;

    /** Change action, e.g. "stock_changed", "order_paid". */
    private String action;

    /** Order number that triggered the change when applicable. */
    private String ordersn;

    /** Change time in epoch seconds. */
    private Long updateTime;

    /** One changed field with its previous and new value. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ChangedValue {

        public ChangedValue() {
        }

        /** Field name, e.g. "reserved_stock". */
        private String name;

        /** Previous value. */
        private Long old;

        /** New value (JSON key is literally {@code "new"}). */
        @JsonProperty("new")
        private Long newValue;
    }
}