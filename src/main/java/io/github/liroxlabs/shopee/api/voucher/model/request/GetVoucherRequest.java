package io.github.liroxlabs.shopee.api.voucher.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.voucher.get_voucher}
 * ({@code GET /api/v2/voucher/get_voucher}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVoucherRequest {

    /** The unique identifier of the voucher to query. */
    private Long voucherId;

    private GetVoucherRequest(Long voucherId) {
        this.voucherId = voucherId;
        validate();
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
}