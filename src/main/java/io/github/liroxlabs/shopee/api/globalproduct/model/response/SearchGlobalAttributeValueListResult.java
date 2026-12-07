package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of
 * {@code v2.global_product.search_global_attribute_value_list}: matched
 * attribute values plus pagination info.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SearchGlobalAttributeValueListResult {

    /** Matched values. */
    private List<ValueEntry> valueList;

    /** Pagination info. */
    private PageInfoEntry pageInfo;

    /** One attribute value. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ValueEntry {

        /** Value id. */
        private Long valueId;

        /** Value name. */
        private String valueName;

        public ValueEntry() {
        }
    }

    /** Pagination info. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PageInfoEntry {

        /** Cursor for the next page. */
        private Long cursor;

        /** Whether there is a next page. */
        private Boolean hasNext;

        public PageInfoEntry() {
        }
    }
}