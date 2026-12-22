package io.github.liroxlabs.shopee.api.brandportal.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One entry of a {@code region_list} request parameter of the BrandPortal
 * (v2.principal.*) endpoints: the principal region to query and the
 * optional currency for its amount-based metrics.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class RegionEntry {

    /** The target region code (e.g. MY, SG, TH, VN, PH, ID). Required. */
    private String region;

    /**
     * The currency for amount-based metrics (LOCAL or USD); defaults to USD
     * when omitted.
     */
    private String currency;

    public RegionEntry(String region, String currency) {
        this.region = region;
        this.currency = currency;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        BrandPortalValidate.required("region", region);
        BrandPortalValidate.currency(currency);
    }
}