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
 * Request of {@code v2.principal.get_principal_livestream_performance}:
 * the overall livestream performance of a principal (per region).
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
public class GetPrincipalLivestreamPerformanceRequest {

    /** Start date of the period in YYYY-MM-DD. Required. */
    private String startDate;

    /** End date of the period in YYYY-MM-DD. Required. */
    private String endDate;

    /** The timezone used for date boundary calculation (e.g. {@code GMT+8}). Required. */
    private String timezone;

    /** The aggregation granularity (e.g. day, week, month, quarter). Required. */
    private String granularity;

    /**
     * The principal regions to query; null or empty queries all regions of
     * the principal.
     */
    private List<RegionEntry> regionList;

    private GetPrincipalLivestreamPerformanceRequest(
            String startDate,
            String endDate,
            String timezone,
            String granularity,
            List<RegionEntry> regionList) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.timezone = timezone;
        this.granularity = granularity;
        this.regionList = regionList;
        validate();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("start_date", startDate);
        m.put("end_date", endDate);
        m.put("timezone", timezone);
        m.put("granularity", granularity);
        m.put("region_list", regionList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        BrandPortalValidate.date("startDate", startDate);
        BrandPortalValidate.date("endDate", endDate);
        BrandPortalValidate.required("timezone", timezone);
        BrandPortalValidate.required("granularity", granularity);
        BrandPortalValidate.optionalList("regionList", regionList, 50);
        if (regionList != null) {
            for (RegionEntry e : regionList) {
                e.validate();
            }
        }
    }
}