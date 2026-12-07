package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.search_unpackaged_model_list}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SearchUnpackagedModelListResult {

    private Integer totalCount;

    /** Pass back as {@code cursor} for the next page. */
    private String nextCursor;

    private List<UnpackagedModelEntry> modelList;

    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class UnpackagedModelEntry {
        private Long itemId;
        private String itemName;

        /** 0 for a no-model item. */
        private Long modelId;

        private String unpackagedSkuId;
    }
}