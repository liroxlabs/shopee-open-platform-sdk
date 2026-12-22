package io.github.liroxlabs.shopee.api.order.model.request;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GetPackageDetailRequestTest {

    @Test
    void packageNumberListInQuery() {
        Map<String, String> m = GetPackageDetailRequest.builder()
                .packageNumberList("OFG1156498731071468,OFG199593509207187")
                .build()
                .toQueryParams();
        assertEquals("OFG1156498731071468,OFG199593509207187", m.get("package_number_list"));
    }

    @Test
    void rejectsMissingPackageNumberList() {
        assertThrows(IllegalArgumentException.class,
                () -> GetPackageDetailRequest.builder().build());
    }

    @Test
    void rejectsMoreThan50Ids() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 51; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append("OFG").append(i);
        }
        assertThrows(IllegalArgumentException.class,
                () -> GetPackageDetailRequest.builder().packageNumberList(sb.toString()).build());
    }
}