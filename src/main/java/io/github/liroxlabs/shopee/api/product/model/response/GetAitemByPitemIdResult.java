package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.get_aitem_by_pitem_id}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAitemByPitemIdResult {

    private List<AitemEntry> aitemList;

    /** One affiliate shop's item corresponding to the P Item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AitemEntry {

        /** ID of the SIP Affiliate Shop. */
        private Long ashopId;

        /** Region of the SIP Affiliate Shop. */
        private String ashopRegion;

        /** ID of the item under the SIP Affiliate Shop. */
        private Long aitemId;

        /** Absent when the P Item has no model. */
        private List<ModelMappingEntry> modelMappingList;
    }

    /** P model to A model mapping. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ModelMappingEntry {
        private Long pmodelId;
        private Long amodelId;
    }
}