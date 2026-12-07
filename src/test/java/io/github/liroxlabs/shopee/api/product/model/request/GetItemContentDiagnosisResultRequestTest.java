package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

class GetItemContentDiagnosisResultRequestTest {

    @Test
    void buildsValidRequest() {
        GetItemContentDiagnosisResultRequest.builder()
                .itemIdList(Arrays.asList(10760653L, 10943921L))
                .build()
                .toPayload();
    }

    @Test
    void rejectsEmptyOrTooLongOrNullEntry() {
        assertThrows(IllegalArgumentException.class,
                () -> GetItemContentDiagnosisResultRequest.builder().itemIdList(new ArrayList<Long>()).build());
        List<Long> tooMany = new ArrayList<Long>();
        for (long i = 0; i < 49; i++) {
            tooMany.add(i);
        }
        assertThrows(IllegalArgumentException.class,
                () -> GetItemContentDiagnosisResultRequest.builder().itemIdList(tooMany).build());
        List<Long> withNull = new ArrayList<Long>();
        withNull.add(null);
        assertThrows(IllegalArgumentException.class,
                () -> GetItemContentDiagnosisResultRequest.builder().itemIdList(withNull).build());
    }
}