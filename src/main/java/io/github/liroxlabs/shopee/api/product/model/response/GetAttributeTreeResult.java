package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.get_attribute_tree}: one entry per requested
 * category, each carrying its attribute tree (values may nest child
 * attributes with the same structure).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAttributeTreeResult {

    private List<CategoryAttributeEntry> list;

    /** One category's attribute trees. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CategoryAttributeEntry {

        private List<AttributeNode> attributeTree;

        private Long categoryId;

        private String warning;
    }

    /** One attribute (values may carry nested child attributes). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AttributeNode {

        private Long attributeId;

        private Boolean mandatory;

        private String name;

        private List<AttributeValueNode> attributeValueList;

        private AttributeInfo attributeInfo;

        private List<MultiLangEntry> multiLang;
    }

    /** One available value of an attribute. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AttributeValueNode {

        private Long valueId;

        private String name;

        private String valueUnit;

        /** Child attributes of the value; same structure as an attribute node. */
        private List<AttributeNode> childAttributeList;

        private List<MultiLangEntry> multiLang;
    }

    /** Attribute extra info. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AttributeInfo {

        /**
         * Input type: 1 = SINGLE_DROP_DOWN, 2 = SINGLE_COMBO_BOX,
         * 3 = FREE_TEXT_FILED, ...
         */
        private Integer inputType;

        /** 0 = no validation, 1 = int, 2 = string, ... */
        private Integer inputValidationType;

        /** 1 = normal, 2 = quantitative with unit. */
        private Integer formatType;

        /** 0 = DD/MM/YYYY, 1 = MM/YYYY, ... */
        private Integer dateFormatType;

        private List<String> attributeUnitList;

        private Integer maxValueCount;

        private String introduction;

        private Boolean isOem;

        /** Whether the attribute has searchable values. */
        private Boolean supportSearchValue;
    }

    /** One translated display value. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class MultiLangEntry {
        private String language;
        private String value;
    }
}