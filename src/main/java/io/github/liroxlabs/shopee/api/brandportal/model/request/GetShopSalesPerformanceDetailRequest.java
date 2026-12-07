package io.github.liroxlabs.shopee.api.brandportal.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.principal.get_shop_sales_performance_detail}:
 * per-shop sales performance of a principal's shops.
 *
 * <p>This is a <b>principal</b> endpoint: the common parameters carry a
 * {@code principal_id} (the Brand Portal principal) and the request is
 * signed with the principal's access token.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopSalesPerformanceDetailRequest {

    /** Start date of the period in YYYY-MM-DD. Required. */
    private String startDate;

    /** End date of the period in YYYY-MM-DD. Required. */
    private String endDate;

    /**
     * The timezone used for date boundary calculation
     * (e.g. {@code GMT+8}). Required.
     */
    private String timezone;

    /**
     * The aggregation granularity (e.g. day, week, month, quarter).
     * Required.
     */
    private String granularity;

    /**
     * The shops to query (at most 50); null or empty queries all shops of
     * the principal.
     */
    private List<ShopEntry> shopList;

    private GetShopSalesPerformanceDetailRequest(Builder b) {
        this.startDate = b.startDate;
        this.endDate = b.endDate;
        this.timezone = b.timezone;
        this.granularity = b.granularity;
        this.shopList = b.shopList;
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
        m.put("shop_list", shopList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        BrandPortalValidate.date("startDate", startDate);
        BrandPortalValidate.date("endDate", endDate);
        BrandPortalValidate.required("timezone", timezone);
        BrandPortalValidate.required("granularity", granularity);
        BrandPortalValidate.optionalList("shopList", shopList, 50);
        if (shopList != null) {
            for (ShopEntry e : shopList) {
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
        private List<ShopEntry> shopList;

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

        public Builder shopList(List<ShopEntry> shopList) {
            this.shopList = shopList;
            return this;
        }

        public GetShopSalesPerformanceDetailRequest build() {
            GetShopSalesPerformanceDetailRequest request =
                    new GetShopSalesPerformanceDetailRequest(this);
            request.validate();
            return request;
        }
    }
}