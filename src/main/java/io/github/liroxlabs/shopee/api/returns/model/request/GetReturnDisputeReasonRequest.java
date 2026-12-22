package io.github.liroxlabs.shopee.api.returns.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.returns.get_return_dispute_reason}
 * ({@code GET /api/v2/returns/get_return_dispute_reason}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetReturnDisputeReasonRequest {

    /** The serial number of the return. */
    private String returnSn;

    private GetReturnDisputeReasonRequest(String returnSn) {
        this.returnSn = returnSn;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("return_sn", returnSn);
        return m;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (returnSn == null || returnSn.isEmpty()) {
            throw new IllegalArgumentException("returnSn is required");
        }
    }
}