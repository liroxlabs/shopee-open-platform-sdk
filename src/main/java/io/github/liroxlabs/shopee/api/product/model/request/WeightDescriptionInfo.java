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
 * The {@code description_info} object of
 * {@code v2.product.get_weight_recommendation} (extended descriptions).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WeightDescriptionInfo {

    private WeightExtendedDescription extendedDescription;

    /** The extended description. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class WeightExtendedDescription {

        /** Required: the extended description fields. */
        private List<WeightDescriptionField> fieldList;
    }
}