package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.ArrayList;
import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_product_certification_rule}
 * ({@code POST /api/v2/product/get_product_certification_rule}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetProductCertificationRuleRequest {

    private Long categoryId;

    private List<CertificationAttributeEntry> attributeList;

    private GetProductCertificationRuleRequest(Builder b) {
        this.categoryId = b.categoryId;
        this.attributeList = b.attributeList == null
                ? null : new ArrayList<CertificationAttributeEntry>(b.attributeList);
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private Long categoryId;
        private List<CertificationAttributeEntry> attributeList;

        /** Required: id of the category. */
        public Builder categoryId(long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        /** Required: item attributes. */
        public Builder attributeList(List<CertificationAttributeEntry> attributeList) {
            this.attributeList = attributeList;
            return this;
        }

        public GetProductCertificationRuleRequest build() {
            GetProductCertificationRuleRequest request = new GetProductCertificationRuleRequest(this);
            request.validate();
            return request;
        }
    }
}