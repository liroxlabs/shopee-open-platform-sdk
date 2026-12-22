package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * One standardise tier variation
 * ({@code standardise_tier_variation} element) shared by
 * {@code init_tier_variation}, {@code update_tier_variation} and
 * {@code create_publish_task}.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class StandardiseTierVariationEntry {

    /** Standardise tier variation ID. */
    private Integer variationId;

    /** Standardise tier variation name. */
    private String variationName;

    /** Standardise tier variation group ID. */
    private Integer variationGroupId;

    /** Standardise tier variation option list. */
    private List<StandardiseOptionEntry> variationOptionList;

    /** One variation option. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class StandardiseOptionEntry {

        /** Option ID. */
        private Integer variationOptionId;

        /** Option value. */
        private String variationOptionName;

        /** Image id of the option. */
        private String imageId;

        public StandardiseOptionEntry() {
        }

        public StandardiseOptionEntry(Integer variationOptionId,
                                      String variationOptionName,
                                      String imageId) {
            this.variationOptionId = variationOptionId;
            this.variationOptionName = variationOptionName;
            this.imageId = imageId;
        }
    }
}