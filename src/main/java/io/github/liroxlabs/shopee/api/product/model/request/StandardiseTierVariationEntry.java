package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.*;

import java.util.List;

/**
 * One standardised tier variation of
 * {@code v2.product.init_tier_variation} / {@code update_tier_variation}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StandardiseTierVariationEntry {

    /** Standardised tier variation ID. */
    private Long variationId;

    /** Standardised tier variation name. */
    private String variationName;

    /** Standardised tier variation group ID. */
    private Long variationGroupId;

    /** Standardised tier variation option list. */
    private List<StandardiseVariationOptionEntry> variationOptionList;

    /** One standardised variation option. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class StandardiseVariationOptionEntry {

        /** Option ID. */
        private Long variationOptionId;

        /** Option value. */
        private String variationOptionName;

        /** Image ID. */
        private String imageId;
    }
}