package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * Request of {@code v2.product.get_product_certification_rule}
 * ({@code POST /api/v2/product/get_product_certification_rule}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetProductCertificationRuleRequest {

    private Long categoryId;

    private List<CertificationAttributeEntry> attributeList;

    private GetProductCertificationRuleRequest(
            Long categoryId,
            List<CertificationAttributeEntry> attributeList) {
        this.categoryId = categoryId;
        this.attributeList = attributeList == null
                ? null : new ArrayList<CertificationAttributeEntry>(attributeList);
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (categoryId == null) {
            throw new IllegalArgumentException("categoryId is required");
        }
        if (attributeList == null || attributeList.isEmpty()) {
            throw new IllegalArgumentException("attributeList is required");
        }
        for (CertificationAttributeEntry attribute : attributeList) {
            if (attribute == null) {
                throw new IllegalArgumentException(
                        "attributeList must not contain null entries");
            }
            attribute.validate();
        }
    }
}