package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collections;

import org.junit.jupiter.api.Test;

class GetProductCertificationRuleRequestTest {

    private GetProductCertificationRuleRequest valid() {
        return GetProductCertificationRuleRequest.builder()
                .categoryId(14646L)
                .attributeList(Collections.singletonList(
                        CertificationAttributeEntry.builder()
                                .attributeId(5357L)
                                .attributeValueList(Collections.singletonList(
                                        CertificationAttributeValueEntry.builder()
                                                .valueId(38173L)
                                                .originalValueName("Red")
                                                .valueUnit("kg")
                                                .build()))
                                .build()))
                .build();
    }

    @Test
    void buildsValidRequest() {
        valid().toPayload();
    }

    @Test
    void rejectsMissingCategoryOrAttributes() {
        assertThrows(IllegalArgumentException.class,
                () -> GetProductCertificationRuleRequest.builder()
                        .attributeList(valid().getAttributeList()).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetProductCertificationRuleRequest.builder()
                        .categoryId(1L).build());
    }

    @Test
    void requiresNameForCustomValueId() {
        assertThrows(IllegalArgumentException.class,
                () -> GetProductCertificationRuleRequest.builder()
                        .categoryId(1L)
                        .attributeList(Collections.singletonList(
                                CertificationAttributeEntry.builder()
                                        .attributeId(1L)
                                        .attributeValueList(Collections.singletonList(
                                                CertificationAttributeValueEntry.builder()
                                                        .valueId(0L)
                                                        .build()))
                                        .build()))
                        .build());
    }
}