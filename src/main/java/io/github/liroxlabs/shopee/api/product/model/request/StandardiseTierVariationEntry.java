package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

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