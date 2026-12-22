package io.github.liroxlabs.shopee.api.voucher.model.request;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;

class AddVoucherRequestTest {

    @Test
    void buildsFixAmountVoucher() {
        AddVoucherRequest.builder()
                .voucherName("testamount")
                .voucherCode("test")
                .startTime(1624719600L)
                .endTime(1624978800L)
                .voucherType(1)
                .rewardType(1)
                .usageQuantity(20000)
                .minBasketPrice(12.01)
                .discountAmount(1.55)
                .displayChannelList(Collections.singletonList(1))
                .build()
                .toPayload();
    }

    @Test
    void buildsPercentageProductVoucher() {
        AddVoucherRequest.builder()
                .voucherName("pct")
                .voucherCode("PCT1")
                .startTime(1624719600L)
                .endTime(1624978800L)
                .voucherType(2)
                .rewardType(2)
                .usageQuantity(10)
                .minBasketPrice(0.0)
                .percentage(22)
                .maxPrice(12.0)
                .itemIdList(Arrays.asList(1223223L, 1223213L))
                .build()
                .toPayload();
    }

    @Test
    void rejectsMismatchedRewardFields() {
        // fix amount without discount_amount
        assertThrows(IllegalArgumentException.class,
                () -> AddVoucherRequest.builder().voucherName("n").voucherCode("c")
                        .startTime(1L).endTime(2L).voucherType(1).rewardType(1)
                        .usageQuantity(1).minBasketPrice(0.0).build());
        // percentage without percentage/max_price
        assertThrows(IllegalArgumentException.class,
                () -> AddVoucherRequest.builder().voucherName("n").voucherCode("c")
                        .startTime(1L).endTime(2L).voucherType(1).rewardType(2)
                        .usageQuantity(1).minBasketPrice(0.0).build());
        // product voucher without item ids
        assertThrows(IllegalArgumentException.class,
                () -> AddVoucherRequest.builder().voucherName("n").voucherCode("c")
                        .startTime(1L).endTime(2L).voucherType(2).rewardType(1)
                        .usageQuantity(1).minBasketPrice(0.0).discountAmount(1.0).build());
        // invalid enums and time range
        assertThrows(IllegalArgumentException.class,
                () -> AddVoucherRequest.builder().voucherName("n").voucherCode("c")
                        .startTime(2L).endTime(1L).voucherType(1).rewardType(1)
                        .usageQuantity(1).minBasketPrice(0.0).discountAmount(1.0).build());
        assertThrows(IllegalArgumentException.class,
                () -> AddVoucherRequest.builder().voucherName("n").voucherCode("c")
                        .startTime(1L).endTime(2L).voucherType(3).rewardType(1)
                        .usageQuantity(1).minBasketPrice(0.0).discountAmount(1.0).build());
    }
}