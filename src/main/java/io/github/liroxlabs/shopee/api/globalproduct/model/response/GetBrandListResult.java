package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.global_product.get_brand_list}: the brands of a
 * category.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBrandListResult {

    /** Brand list. */
    private List<BrandEntry> brandList;

    /** Whether the list is more than one page. */
    private Boolean hasNextPage;

    /** Offset for the next request. */
    private Integer nextOffset;

    /** Whether the brand attribute is mandatory. */
    private Boolean isMandatory;

    /** Input type, e.g. "DROP_DOWN" / "TEXT_FIELD". */
    private String inputType;

    /** One brand. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BrandEntry {

        /** Id of brand. */
        private Long brandId;

        /** Original name of brand. */
        private String originalBrandName;

        /** Display name of brand. */
        private String displayBrandName;

        public BrandEntry() {
        }
    }
}