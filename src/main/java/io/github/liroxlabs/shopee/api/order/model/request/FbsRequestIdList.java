package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.Collections;
import java.util.List;

/**
 * The {@code request_id_list} wrapper of the FBS invoice APIs
 * ({@code v2.order.get_fbs_invoices_result} and
 * {@code v2.order.download_fbs_invoices}): the list of task identifiers
 * returned by {@code v2.order.generate_fbs_invoices}.
 */
@Getter
@ToString
@EqualsAndHashCode
public class FbsRequestIdList {

    /** Task identifiers to query / download. Required, non-empty. */
    private final List<Long> requestId;

    @Builder
    private FbsRequestIdList(List<Long> requestId) {
        this.requestId = requestId;
    }

    /** Convenience factory for a single task id. */
    public static FbsRequestIdList of(long requestId) {
        return builder().requestId(Collections.singletonList(requestId)).build();
    }

    /**
     * Validates that at least one request id is present.
     *
     * @throws IllegalArgumentException when the list is null or empty
     */
    public void validate() {
        if (requestId == null || requestId.isEmpty()) {
            throw new IllegalArgumentException("requestId must contain at least one id");
        }
    }
}