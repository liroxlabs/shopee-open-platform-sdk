package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.order.get_fbs_invoices_result}
 * ({@code POST /api/v2/order/get_fbs_invoices_result}).
 * Consults the status of previously requested FBS tax document batch
 * downloads (created by {@code v2.order.generate_fbs_invoices}).
 *
 * <p>Note: this endpoint returns its payload at the <b>top level</b> of the
 * envelope (field {@code result_list}) with a numeric {@code error}
 * (0 = success) - the facade applies the corresponding {@code dataField}.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetFbsInvoicesResultRequest {

    private final FbsRequestIdList requestIdList;

    private GetFbsInvoicesResultRequest(Builder b) {
        this.requestIdList = b.requestIdList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** The request as its JSON payload. */
    public Object toPayload() {
        return this;
    }

    /** Validates the required fields. */
    public void validate() {
        if (requestIdList == null) {
            throw new IllegalArgumentException("requestIdList is required");
        }
        requestIdList.validate();
    }

    public static final class Builder {

        private FbsRequestIdList requestIdList;

        /** Required: the task identifiers to query (from generate_fbs_invoices). */
        public Builder requestIdList(FbsRequestIdList requestIdList) {
            this.requestIdList = requestIdList;
            return this;
        }

        /** Convenience overload for a single task id. */
        public Builder requestIdList(long requestId) {
            this.requestIdList = FbsRequestIdList.of(requestId);
            return this;
        }

        public GetFbsInvoicesResultRequest build() {
            GetFbsInvoicesResultRequest request = new GetFbsInvoicesResultRequest(this);
            request.validate();
            return request;
        }
    }
}