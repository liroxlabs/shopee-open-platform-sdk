package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.get_variations}.
 *
 * <p>Note: this endpoint wraps its payload in the {@code data} envelope
 * field instead of {@code response} (handled via the request's dataField).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVariationsResult {

    private List<StandardiseVariationTreeEntry> standardiseVariationList;

    /** One standardised tier variation of the category. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class StandardiseVariationTreeEntry {

        private Long variationId;

        private String variationName;

        private List<StandardiseVariationGroupEntry> variationGroupList;
    }

    /** One variation group. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class StandardiseVariationGroupEntry {

        private Long variationGroupId;

        private String variationGroupName;

        private List<StandardiseVariationOptionTreeEntry> variationOptionList;
    }

    /** One variation option. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class StandardiseVariationOptionTreeEntry {
        private Long variationOptionId;
        private String variationOptionName;
    }
}