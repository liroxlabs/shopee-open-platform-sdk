package io.github.liroxlabs.shopee.api.order.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.api.common.Pagination;
import io.github.liroxlabs.shopee.core.json.JsonMapper;

class SearchPackageListRequestTest {

    @Test
    void serializesFilterPaginationAndSort() {
        SearchPackageFilter filter = new SearchPackageFilter();
        filter.setPackageStatus(2);
        filter.setProductLocationIds(Arrays.asList("VN0005EIZ"));
        filter.setLogisticsChannelIds(Arrays.asList(50021));
        filter.setFulfillmentType(2);
        filter.setInvoicePending(false);

        Pagination pagination = new Pagination();
        pagination.setPageSize(5);
        pagination.setCursor("");

        SearchPackageSort sort = new SearchPackageSort();
        sort.setSortType(1);
        sort.setAscending(false);

        SearchPackageListRequest request = SearchPackageListRequest.builder()
                .filter(filter)
                .pagination(pagination)
                .sort(sort)
                .build();

        String json = new JsonMapper().writeValueAsString(request.toPayload());
        assertEquals(
                "{\"filter\":{\"package_status\":2,\"product_location_ids\":[\"VN0005EIZ\"],"
                        + "\"logistics_channel_ids\":[50021],\"fulfillment_type\":2,"
                        + "\"invoice_pending\":false},"
                        + "\"pagination\":{\"page_size\":5,\"cursor\":\"\"},"
                        + "\"sort\":{\"sort_type\":1,\"ascending\":false}}",
                json);
    }

    @Test
    void omitsNullObjects() {
        Pagination pagination = new Pagination();
        pagination.setPageSize(10);

        String json = new JsonMapper().writeValueAsString(
                SearchPackageListRequest.builder().pagination(pagination).build().toPayload());
        assertEquals("{\"pagination\":{\"page_size\":10}}", json);
    }

    @Test
    void rejectsMissingPagination() {
        assertThrows(IllegalArgumentException.class,
                () -> SearchPackageListRequest.builder().build());
    }

    @Test
    void rejectsPageSizeOutOfRange() {
        Pagination pagination = new Pagination();
        pagination.setPageSize(101);
        assertThrows(IllegalArgumentException.class,
                () -> SearchPackageListRequest.builder().pagination(pagination).build());
    }
}