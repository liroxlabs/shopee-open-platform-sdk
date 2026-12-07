package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.search_attribute_value_list}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SearchAttributeValueListResult {

    private List<PredefinedValueEntry> valueList;

    private PageInfo pageInfo;

    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PredefinedValueEntry {
        private Long valueId;
        private String valueName;
    }

    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PageInfo {
        private Long cursor;
        private Boolean hasNext;
    }
}