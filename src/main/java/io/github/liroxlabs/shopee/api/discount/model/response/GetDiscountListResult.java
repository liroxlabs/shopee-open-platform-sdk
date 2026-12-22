package io.github.liroxlabs.shopee.api.discount.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.discount.get_discount_list}
 * ({@code GET /api/v2/discount/get_discount_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetDiscountListResult {

    /** The discounts created in this shop. */
    private List<DiscountListItemEntry> discountList;

    /** Whether more pages are available. */
    private Boolean more;

    /** One discount of the list. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DiscountListItemEntry {

        /** The status of the discount. */
        private String status;

        /** Title of the discount. */
        private String discountName;

        private Long discountId;

        private Long startTime;

        private Long endTime;

        /** Source of the discount: 7 = live stream, 1 = admin, 0 = others. */
        private Integer source;
    }
}