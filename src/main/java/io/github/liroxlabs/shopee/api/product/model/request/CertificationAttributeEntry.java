package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.*;

import java.util.List;

/**
 * One item attribute of {@link GetProductCertificationRuleRequest}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CertificationAttributeEntry {

    private Long attributeId;

    private List<CertificationAttributeValueEntry> attributeValueList;

    public void validate() {
        if (attributeId == null) {
            throw new IllegalArgumentException("attributeId is required");
        }
        if (attributeValueList == null || attributeValueList.isEmpty()) {
            throw new IllegalArgumentException("attributeValueList is required");
        }
        for (CertificationAttributeValueEntry value : attributeValueList) {
            if (value == null) {
                throw new IllegalArgumentException(
                        "attributeValueList must not contain null entries");
            }
            value.validate();
        }
    }
}