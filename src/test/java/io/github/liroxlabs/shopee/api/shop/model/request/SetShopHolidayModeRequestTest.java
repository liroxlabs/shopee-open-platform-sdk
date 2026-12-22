package io.github.liroxlabs.shopee.api.shop.model.request;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class SetShopHolidayModeRequestTest {

    @Test
    void buildsValidRequest() {
        SetShopHolidayModeRequest.builder()
                .holidayModeOn(true)
                .holidayModeType(1)
                .holidayModeStartTime(1770883200L)
                .holidayModeEndTime(1773305999L)
                .holidayModeDescription("Spring Festival")
                .build()
                .toPayload();
    }

    @Test
    void rejectsInvalidRequests() {
        assertThrows(IllegalArgumentException.class,
                () -> SetShopHolidayModeRequest.builder().holidayModeType(1)
                        .holidayModeStartTime(1L).holidayModeEndTime(2L)
                        .holidayModeDescription("d").build());
        assertThrows(IllegalArgumentException.class,
                () -> SetShopHolidayModeRequest.builder().holidayModeOn(true)
                        .holidayModeType(5)
                        .holidayModeStartTime(1L).holidayModeEndTime(2L)
                        .holidayModeDescription("d").build());
        assertThrows(IllegalArgumentException.class,
                () -> SetShopHolidayModeRequest.builder().holidayModeOn(true)
                        .holidayModeType(0)
                        .holidayModeStartTime(2L).holidayModeEndTime(1L)
                        .holidayModeDescription("d").build());
        assertThrows(IllegalArgumentException.class,
                () -> SetShopHolidayModeRequest.builder().holidayModeOn(true)
                        .holidayModeType(0)
                        .holidayModeStartTime(1L).holidayModeEndTime(2L)
                        .holidayModeDescription("").build());
    }
}