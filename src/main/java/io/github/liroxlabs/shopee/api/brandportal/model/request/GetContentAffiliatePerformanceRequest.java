package io.github.liroxlabs.shopee.api.brandportal.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.principal.get_content_affiliate_performance}:
 * affiliate performance of specific content items (per shop), with
 * cursor-based pagination of the details.
 *
 * <p>This is a <b>principal</b> endpoint: the common parameters carry a
 * {@code principal_id} and the request is signed with the principal's
 * access token.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetContentAffiliatePerformanceRequest {

    /** Start date of the period in YYYY-MM-DD. Required. */
    private String startDate;

    /** End date of the period in YYYY-MM-DD. Required. */
    private String endDate;

    /** The timezone used for date boundary calculation (e.g. {@code GMT+8}). Required. */
    private String timezone;

    /** The aggregation granularity (e.g. day, week, month, quarter). Required. */
    private String granularity;

    /**
     * The shops and content ids to query (1..100 entries); null or empty
     * queries all eligible content of the principal.
     */
    private List<ContentEntry> contentList;

    /**
     * The number of detail records to return (pagination); only used when
     * {@code contentList} is omitted or empty.
     */
    private Long pageSize;

    /**
     * The zero-based offset of the first detail record (pagination); only
     * used when {@code contentList} is omitted or empty.
     */
    private Long cursor;

    private GetContentAffiliatePerformanceRequest(Builder b) {
        this.startDate = b.startDate;
        this.endDate = b.endDate;
        this.timezone = b.timezone;
        this.granularity = b.granularity;
        this.contentList = b.contentList;
        this.pageSize = b.pageSize;
        this.cursor = b.cursor;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("start_date", startDate);
        m.put("end_date", endDate);
        m.put("timezone", timezone);
        m.put("granularity", granularity);
        m.put("content_list", contentList);
        m.put("page_size", pageSize);
        m.put("cursor", cursor);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        BrandPortalValidate.date("startDate", startDate);
        BrandPortalValidate.date("endDate", endDate);
        BrandPortalValidate.required("timezone", timezone);
        BrandPortalValidate.required("granularity", granularity);
        BrandPortalValidate.optionalList("contentList", contentList, 100);
        if (contentList != null) {
            for (ContentEntry e : contentList) {
                e.validate();
            }
        }
        BrandPortalValidate.positive("pageSize", pageSize);
        BrandPortalValidate.nonNegative("cursor", cursor);
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String startDate;
        private String endDate;
        private String timezone;
        private String granularity;
        private List<ContentEntry> contentList;
        private Long pageSize;
        private Long cursor;

        public Builder startDate(String startDate) {
            this.startDate = startDate;
            return this;
        }

        public Builder endDate(String endDate) {
            this.endDate = endDate;
            return this;
        }

        public Builder timezone(String timezone) {
            this.timezone = timezone;
            return this;
        }

        public Builder granularity(String granularity) {
            this.granularity = granularity;
            return this;
        }

        public Builder contentList(List<ContentEntry> contentList) {
            this.contentList = contentList;
            return this;
        }

        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder cursor(Long cursor) {
            this.cursor = cursor;
            return this;
        }

        public GetContentAffiliatePerformanceRequest build() {
            GetContentAffiliatePerformanceRequest request =
                    new GetContentAffiliatePerformanceRequest(this);
            request.validate();
            return request;
        }
    }
}