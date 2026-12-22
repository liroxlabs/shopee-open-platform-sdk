package io.github.liroxlabs.shopee.api.firstmile.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.first_mile.get_unbind_order_list}: the orders of a
 * shop not yet bound to a first-mile tracking number (paged by cursor).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetUnbindOrderListResult {

    /** Whether more orders exist beyond this page. */
    private Boolean more;

    /** The cursor for the next page when {@link #more} is true. */
    private String nextCursor;

    /** The unbound orders of the current page. */
    private List<UnbindOrderEntry> orderList;

    /** One unbound order. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class UnbindOrderEntry {

        /** Shopee's unique identifier for the order. */
        private String orderSn;

        /** The package number under the order (via response_optional_fields). */
        private String packageNumber;

        /** The order logistics status (via response_optional_fields). */
        private String logisticsStatus;

        public UnbindOrderEntry() {
        }
    }
}