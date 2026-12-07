package io.github.liroxlabs.shopee.api.order.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.order.enums.BookingStatus;

/**
 * Payload of {@code v2.order.get_booking_list} (the {@code response} object).
 *
 * <p>Cursor-based pagination: when {@code more} is true, pass the
 * {@code nextCursor} reported in the booking list items as {@code cursor}
 * in the next call (Shopee documents the cursor on the list items).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBookingListResult {

    /** Whether the booking list spans more than one page. */
    private boolean more;

    /** The bookings of this page. */
    private List<BookingListItem> bookingList;

    /** One booking of the list. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BookingListItem {

        /** Shopee's unique identifier for the booking. */
        private String bookingSn;

        /** Shopee's unique identifier for the order (only for MATCHED bookings). */
        private String orderSn;

        /** READY_TO_SHIP / PROCESSED / SHIPPED / CANCELLED / MATCHED. */
        private BookingStatus bookingStatus;

        /**
         * Cursor for the next call (Shopee documents it on the list items;
         * empty string when no more pages).
         */
        private String nextCursor;
    }
}