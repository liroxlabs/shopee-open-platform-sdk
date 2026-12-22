package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.global_product.get_variations}: the standardise
 * variations of a leaf category. Note: this endpoint carries the result
 * in the {@code data} field of the envelope (the facade binds it with
 * {@code dataField("data")}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVariationsResult {

    /** Standardise variation list. */
    private List<VariationEntry> standardiseVariationList;

    /** One standardise variation. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class VariationEntry {

        /** Variation id. */
        private Long variationId;

        /** Variation name. */
        private String variationName;

        /** Variation group list. */
        private List<VariationGroupEntry> variationGroupList;

        public VariationEntry() {
        }

        /** One variation group. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class VariationGroupEntry {

            /** Variation group id. */
            private Long variationGroupId;

            /** Variation group name. */
            private String variationGroupName;

            /** Variation option list. */
            private List<VariationOptionEntry> variationOptionList;

            public VariationGroupEntry() {
            }

            /** One variation option. */
            @Getter
            @Setter
            @ToString
            @EqualsAndHashCode
            public static class VariationOptionEntry {

                /** Variation option id. */
                private Long variationOptionId;

                /** Variation option name. */
                private String variationOptionName;

                public VariationOptionEntry() {
                }
            }
        }
    }
}