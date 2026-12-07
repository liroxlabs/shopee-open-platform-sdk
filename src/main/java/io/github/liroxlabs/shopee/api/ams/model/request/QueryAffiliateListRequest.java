package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ams.query_affiliate_list}: query affiliate details by
 * id list or by name (fuzzy).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class QueryAffiliateListRequest {

    /** Maximum number of affiliate ids per call. */
    public static final int MAX_AFFILIATE_IDS = 200;

    /** Query type: 1 = by affiliate id list, 2 = by name (fuzzy). */
    private Integer queryType;

    /**
     * Affiliate ids, comma separated (e.g. {@code "1,2,3"}), at most 200.
     * Required when {@code queryType == 1}.
     */
    private String affiliateIdList;

    /** Affiliate name for fuzzy search. Required when {@code queryType == 2}. */
    private String name;

    private QueryAffiliateListRequest(Builder b) {
        this.queryType = b.queryType;
        this.affiliateIdList = b.affiliateIdList;
        this.name = b.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("query_type", String.valueOf(queryType));
        if (affiliateIdList != null) {
            m.put("affiliate_id_list", affiliateIdList);
        }
        if (name != null) {
            m.put("name", name);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (queryType == null || (queryType != 1 && queryType != 2)) {
            throw new IllegalArgumentException("queryType must be 1 (by id) or 2 (by name)");
        }
        if (queryType == 1) {
            if (affiliateIdList == null || affiliateIdList.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "affiliateIdList is required when queryType is 1");
            }
            int count = 0;
            for (String part : affiliateIdList.split(",")) {
                if (!part.trim().isEmpty()) {
                    count++;
                }
            }
            if (count == 0) {
                throw new IllegalArgumentException("affiliateIdList is required");
            }
            if (count > MAX_AFFILIATE_IDS) {
                throw new IllegalArgumentException(
                        "affiliateIdList must contain at most "
                                + MAX_AFFILIATE_IDS + " ids");
            }
        } else if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "name is required when queryType is 2");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer queryType;
        private String affiliateIdList;
        private String name;

        public Builder queryType(Integer queryType) {
            this.queryType = queryType;
            return this;
        }

        public Builder affiliateIdList(String affiliateIdList) {
            this.affiliateIdList = affiliateIdList;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public QueryAffiliateListRequest build() {
            QueryAffiliateListRequest request = new QueryAffiliateListRequest(this);
            request.validate();
            return request;
        }
    }
}