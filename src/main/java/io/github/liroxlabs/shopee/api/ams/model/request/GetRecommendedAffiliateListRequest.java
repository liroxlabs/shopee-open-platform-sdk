package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ams.get_recommended_affiliate_list}: list the
 * affiliates recommended for the shop.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetRecommendedAffiliateListRequest {

    /** Page size (required, positive). */
    private Integer pageSize;

    private GetRecommendedAffiliateListRequest(Builder b) {
        this.pageSize = b.pageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("page_size", String.valueOf(pageSize));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (pageSize == null || pageSize <= 0) {
            throw new IllegalArgumentException("pageSize is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer pageSize;

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public GetRecommendedAffiliateListRequest build() {
            GetRecommendedAffiliateListRequest request =
                    new GetRecommendedAffiliateListRequest(this);
            request.validate();
            return request;
        }
    }
}