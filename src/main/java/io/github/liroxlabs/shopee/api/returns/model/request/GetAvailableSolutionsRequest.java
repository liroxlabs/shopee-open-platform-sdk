package io.github.liroxlabs.shopee.api.returns.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.returns.get_available_solutions}
 * ({@code GET /api/v2/returns/get_available_solutions}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAvailableSolutionsRequest {

    /** The serial number of the return. */
    private String returnSn;

    private GetAvailableSolutionsRequest(Builder b) {
        this.returnSn = b.returnSn;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String returnSn;

        public Builder returnSn(String returnSn) {
            this.returnSn = returnSn;
            return this;
        }

        public GetAvailableSolutionsRequest build() {
            GetAvailableSolutionsRequest request = new GetAvailableSolutionsRequest(this);
            request.validate();
            return request;
        }
    }
}