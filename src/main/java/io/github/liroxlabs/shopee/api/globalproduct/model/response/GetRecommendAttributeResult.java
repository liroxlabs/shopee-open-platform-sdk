package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.global_product.get_recommend_attribute}:
 * recommended attributes with their values.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetRecommendAttributeResult {

    /** Attribute info list. */
    private List<AttributeEntry> attributeList;

    /** One recommended attribute. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AttributeEntry {

        /** ID of attribute. */
        private Long attributeId;

        /** Value list of this attribute. */
        private List<ValueEntry> attributeValueList;

        public AttributeEntry() {
        }

        /** One recommended attribute value. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class ValueEntry {

            /** ID of attribute value. */
            private Long valueId;

            public ValueEntry() {
            }
        }
    }
}