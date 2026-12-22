package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GetItemListByContentDiagnosisRequestTest {

    @Test
    void defaultsOffsetToEmpty() {
        GetItemListByContentDiagnosisRequest request = GetItemListByContentDiagnosisRequest.builder()
                .pageSize(5)
                .qualityLevel(Arrays.asList(1, 2))
                .build();
        assertEquals("", request.getOffset());
        request.toPayload();
    }

    @Test
    void rejectsInvalidValues() {
        assertThrows(IllegalArgumentException.class,
                () -> GetItemListByContentDiagnosisRequest.builder().qualityLevel(Arrays.asList(1)).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetItemListByContentDiagnosisRequest.builder().pageSize(0).qualityLevel(Arrays.asList(1)).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetItemListByContentDiagnosisRequest.builder().pageSize(49).qualityLevel(Arrays.asList(1)).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetItemListByContentDiagnosisRequest.builder().pageSize(5).build());
    }
}