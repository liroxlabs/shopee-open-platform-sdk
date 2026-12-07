package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.global_product.get_attribute_tree}: the attribute
 * trees of the requested categories.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAttributeTreeResult {

    /** One result per requested category. */
    private List<CategoryEntry> list;

    /** One category result. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CategoryEntry {

        /** The attribute trees of the category. */
        private List<AttributeTreeEntry> attributeTree;

        /** Category id. */
        private Long categoryId;

        /** Warning message. */
        private String warning;

        public CategoryEntry() {
        }
    }

    /** One attribute node (the value's {@code childAttributeList} uses
     * the same structure). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AttributeTreeEntry {

        /** Attribute id. */
        private Long attributeId;

        /** Whether the attribute is mandatory. */
        private Boolean mandatory;

        /** Attribute name. */
        private String name;

        /** All available values of this attribute. */
        private List<AttributeValueEntry> attributeValueList;

        /** Extra info of the attribute. */
        private AttributeInfoEntry attributeInfo;

        /** Translations of the attribute name. */
        private List<LangEntry> multiLang;

        public AttributeTreeEntry() {
        }

        /** One attribute value. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class AttributeValueEntry {

            /** Value id. */
            private Long valueId;

            /** Value name. */
            private String name;

            /** Value unit. */
            private String valueUnit;

            /** Child attributes of this value (same shape as
             * {@link AttributeTreeEntry}). */
            private List<AttributeTreeEntry> childAttributeList;

            /** Translation of the value name. */
            private LangEntry multiLang;

            public AttributeValueEntry() {
            }
        }

        /** Extra info of an attribute. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class AttributeInfoEntry {

            /**
             * Input type: 1 = SINGLE_DROP_DOWN, 2 = SINGLE_COMBO_BOX,
             * 3 = FREE_TEXT_FIELD, 4 = MULTI_DROP_DOWN, ...
             */
            private Integer inputType;

            /** Input validation type: 0 = no validation, 1 = int, 2 =
             * string, ... */
            private Integer inputValidationType;

            /** Format type: 1 = normal, 2 = quantitative with unit. */
            private Integer formatType;

            /**
             * Date format type: 0 = DD/MM/YYYY, 1 = MM/YYYY, ...
             */
            private Integer dateFormatType;

            /** Available units of the attribute. */
            private List<String> attributeUnitList;

            /** Regions the attribute is mandatory for. */
            private List<String> mandatoryRegion;

            /** Max selected value count. */
            private Integer maxValueCount;

            /** Introduction of special attribute. */
            private String introduction;

            /** Whether the attribute is OEM. */
            private Boolean isOem;

            /** Whether the attribute has searchable values. */
            private Boolean supportSearchValue;

            public AttributeInfoEntry() {
            }
        }

        /** One language/value pair. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class LangEntry {

            /** Language. */
            private String language;

            /** Translated value. */
            private String value;

            public LangEntry() {
            }
        }
    }
}