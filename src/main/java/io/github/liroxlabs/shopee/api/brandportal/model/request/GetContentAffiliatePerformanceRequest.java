package io.github.liroxlabs.shopee.api.brandportal.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.principal.get_content_affiliate_performance}:
 * affiliate performance of specific content items (per shop), with
 * cursor-based pagination of the details.
 *
 * <p>This is a <b>principal</b> endpoint: the common parameters carry a
 * {@code principal_id} and the request is signed with the principal's
 * access token.
 */
@Builder(builderClassName = "Builder")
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

    private GetContentAffiliatePerformanceRequest(
            String startDate,
            String endDate,
            String timezone,
            String granularity,
            List<ContentEntry> contentList,
            Long pageSize,
            Long cursor) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.timezone = timezone;
        this.granularity = granularity;
        this.contentList = contentList;
        this.pageSize = pageSize;
        this.cursor = cursor;
        validate();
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
}