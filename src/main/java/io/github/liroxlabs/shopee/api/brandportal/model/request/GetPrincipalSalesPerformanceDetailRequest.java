package io.github.liroxlabs.shopee.api.brandportal.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.principal.get_principal_sales_performance_detail}:
 * the overall sales performance of a principal (per region).
 *
 * <p>This is a <b>principal</b> endpoint: the common parameters carry a
 * {@code principal_id} and the request is signed with the principal's
 * access token.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPrincipalSalesPerformanceDetailRequest {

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

    private GetPrincipalSalesPerformanceDetailRequest(Builder b) {
        this.startDate = b.startDate;
        this.endDate = b.endDate;
        this.timezone = b.timezone;
        this.granularity = b.granularity;
        this.regionList = b.regionList;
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String startDate;
        private String endDate;
        private String timezone;
        private String granularity;
        private List<RegionEntry> regionList;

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

        public Builder regionList(List<RegionEntry> regionList) {
            this.regionList = regionList;
            return this;
        }

        public GetPrincipalSalesPerformanceDetailRequest build() {
            GetPrincipalSalesPerformanceDetailRequest request =
                    new GetPrincipalSalesPerformanceDetailRequest(this);
            request.validate();
            return request;
        }
    }
}