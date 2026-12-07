package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.get_product_certification_rule}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetProductCertificationRuleResult {

    private List<CertificationRuleEntry> certificationRuleList;

    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CertificationRuleEntry {

        /** Type of certification (the doc says always 1). */
        private Long certificationType;

        /** Whether this certification is mandatory for the product. */
        private Boolean isMandatory;

        private Integer permitId;

        /** Permit type name. */
        private String name;
    }
}