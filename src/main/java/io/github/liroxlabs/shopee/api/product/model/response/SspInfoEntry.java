package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One SSP detail as returned by {@code v2.product.get_ssp_detail}
 * (single) and {@code v2.product.search_ssp_list} (list).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SspInfoEntry {

    private Long sspId;

    private String title;

    private List<String> images;

    private List<SspCategoryEntry> categoryPath;

    private String description;

    private List<SspAttributeEntry> attributes;

    private SspBrandEntry brand;

    private List<SspTierVariationEntry> tierVariation;

    private List<SspCsspEntry> cssps;

    /** SSP profile type. */
    private Integer profileType;

    /** One category of the SSP path. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SspCategoryEntry {
        private Long categoryId;
        private String categoryName;
        private String displayName;
    }

    /** One attribute of the SSP. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SspAttributeEntry {

        private Integer attrId;

        private String attrName;

        private String attrDisplayName;

        private List<SspAttributeValueEntry> attrValInfo;

        private Integer inputType;

        private Integer inputValidator;

        private Integer formatType;

        private Integer datetimeFormat;
    }

    /** One attribute value. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SspAttributeValueEntry {

        private Long attrValId;

        private String attrVal;

        private String attrValDisplayName;

        /** Custom value when applicable. */
        private String customValue;
    }

    /** Brand of the SSP. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SspBrandEntry {
        private Long brandId;
        private String displayName;
    }

    /** One tier variation of the SSP. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SspTierVariationEntry {
        private String name;
        private List<String> options;
        private List<String> images;
    }

    /** One country-specific product under the SSP. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SspCsspEntry {

        private Long sspId;

        private Long csspId;

        private String title;

        private List<String> images;

        /** Tier option indices identifying the CSSP variation. */
        private List<Integer> tierIndices;

        private String desc;

        private Long brandId;

        private List<SspAttributeEntry> attributes;

        private List<SspTierVariationEntry> tierVariation;

        private String brandName;
    }
}