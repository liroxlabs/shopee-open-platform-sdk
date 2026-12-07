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
 * One tier (variation) entry of
 * {@code v2.product.init_tier_variation} / {@code update_tier_variation}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TierVariationEntry {

    /** Variation name. */
    private String name;

    /** Options of this variation. */
    private List<TierVariationOptionEntry> optionList;

    /** One option of a variation. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class TierVariationOptionEntry {

        /** Option name. */
        private String option;

        /** Image of the option. */
        private TierVariationOptionImage image;
    }

    /** Image of a variation option. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class TierVariationOptionImage {
        private String imageId;
        private String imageUrl;
    }
}