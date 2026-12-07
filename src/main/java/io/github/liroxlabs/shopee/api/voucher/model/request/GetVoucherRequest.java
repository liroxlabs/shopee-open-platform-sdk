package io.github.liroxlabs.shopee.api.voucher.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.voucher.get_voucher}
 * ({@code GET /api/v2/voucher/get_voucher}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVoucherRequest {

    /** The unique identifier of the voucher to query. */
    private Long voucherId;

    private GetVoucherRequest(Builder b) {
        this.voucherId = b.voucherId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (voucherId != null) {
            m.put("voucher_id", String.valueOf(voucherId));
        }
        return m;
    }

    /**
     * @throws IllegalArgumentException when the voucher id is missing
     */
    public void validate() {
        if (voucherId == null) {
            throw new IllegalArgumentException("voucherId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long voucherId;

        public Builder voucherId(Long voucherId) {
            this.voucherId = voucherId;
            return this;
        }

        public GetVoucherRequest build() {
            GetVoucherRequest request = new GetVoucherRequest(this);
            request.validate();
            return request;
        }
    }
}