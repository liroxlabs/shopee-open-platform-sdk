package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.get_brand_list}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBrandListResult {

    private List<BrandEntry> brandList;

    /** Whether more pages follow. */
    private Boolean hasNextPage;

    /** Use as the next request {@code offset} when {@code hasNextPage}. */
    private Long nextOffset;

    /** Whether the brand is mandatory for this category. */
    private Boolean isMandatory;

    /** Input type, e.g. {@code DROP_DOWN} / {@code TEXT_FILED}. */
    private String inputType;

    /** One brand entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BrandEntry {

        private Long brandId;

        /** Original name of the brand. */
        private String originalBrandName;

        /** Display name of the brand (language dependent). */
        private String displayBrandName;
    }
}