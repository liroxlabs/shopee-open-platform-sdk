package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * One item attribute ({@code attribute_list} element) shared by
 * {@code add_global_item} and {@code update_global_item}.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AttributeEntry {

    /** ID of attribute. */
    private Long attributeId;

    /** Value list of this attribute. */
    private List<AttributeValueEntry> attributeValueList;

    public AttributeEntry(Long attributeId, List<AttributeValueEntry> attributeValueList) {
        this.attributeId = attributeId;
        this.attributeValueList = attributeValueList;
    }

    /** One attribute value. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AttributeValueEntry {

        /**
         * ID of attribute value; upload 0 together with
         * {@code originalValueName} for custom values.
         */
        private Long valueId;

        /** Name of attribute value. */
        private String originalValueName;

        /** Unit of attribute value (quantitative attribute only). */
        private String valueUnit;

        public AttributeValueEntry() {
        }

        public AttributeValueEntry(Long valueId, String originalValueName,
                                   String valueUnit) {
            this.valueId = valueId;
            this.originalValueName = originalValueName;
            this.valueUnit = valueUnit;
        }
    }
}