package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class GetBatchTaskResultRequestTest {

    @Test
    void fieldsInQuery() {
        Map<String, String> m = GetBatchTaskResultRequest.builder()
                .taskType(GetBatchTaskResultRequest.TaskType.PUBLISH_OUTLET)
                .taskId(900000001L)
                .build()
                .toQueryParams();
        assertEquals("3", m.get("task_type"));
        assertEquals("900000001", m.get("task_id"));
        assertEquals(2, m.size());
    }

    @Test
    void rejectsMissingFields() {
        assertThrows(IllegalArgumentException.class,
                () -> GetBatchTaskResultRequest.builder().taskId(1L).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetBatchTaskResultRequest.builder()
                        .taskType(GetBatchTaskResultRequest.TaskType.PRICE).build());
    }
}