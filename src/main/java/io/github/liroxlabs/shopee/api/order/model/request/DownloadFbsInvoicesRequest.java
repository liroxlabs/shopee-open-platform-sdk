package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.order.download_fbs_invoices}
 * ({@code POST /api/v2/order/download_fbs_invoices}).
 * Downloads FBS tax documents once the corresponding
 * {@code generate_fbs_invoices} task reports status READY
 * (check with {@code v2.order.get_fbs_invoices_result}).
 *
 * <p>The request object is optional per the API docs; when omitted the
 * endpoint applies its own selection.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class DownloadFbsInvoicesRequest {

    private final FbsRequestIdList requestIdList;

    private DownloadFbsInvoicesRequest(Builder b) {
        this.requestIdList = b.requestIdList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** The request as its JSON payload (null fields are omitted by the mapper). */
    public Object toPayload() {
        return this;
    }

    /** Validates the fields. */
    public void validate() {
        if (requestIdList != null) {
            requestIdList.validate();
        }
    }

    public static final class Builder {

        private FbsRequestIdList requestIdList;

        /** Optional: the task identifiers to download (from generate_fbs_invoices). */
        public Builder requestIdList(FbsRequestIdList requestIdList) {
            this.requestIdList = requestIdList;
            return this;
        }

        /** Convenience overload for a single task id. */
        public Builder requestIdList(long requestId) {
            this.requestIdList = FbsRequestIdList.of(requestId);
            return this;
        }

        public DownloadFbsInvoicesRequest build() {
            DownloadFbsInvoicesRequest request = new DownloadFbsInvoicesRequest(this);
            request.validate();
            return request;
        }
    }
}