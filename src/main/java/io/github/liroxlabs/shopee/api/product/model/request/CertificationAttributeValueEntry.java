package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One attribute value of
 * {@link GetProductCertificationRuleRequest}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CertificationAttributeValueEntry {

    /**
     * Id of the attribute value. Upload 0 when the value is custom (then
     * {@link #originalValueName} is mandatory).
     */
    private Long valueId;

    /**
     * Value name. Mandatory when valueId = 0; for DATE_TYPE/TIMESTAMP_TYPE
     * attributes use yyyy-mm-dd / yyyy-mm-dd hh:mm:ss.
     */
    private String originalValueName;

    /** Unit of quantitative attribute values (e.g. kg). */
    private String valueUnit;

    public void validate() {
        if (valueId == null) {
            throw new IllegalArgumentException("valueId is required");
        }
        if (valueId == 0L
                && (originalValueName == null || originalValueName.isEmpty())) {
            throw new IllegalArgumentException(
                    "originalValueName is required when valueId is 0");
        }
    }
}