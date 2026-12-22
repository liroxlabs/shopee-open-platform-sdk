package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.get_weight_recommendation}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetWeightRecommendationResult {

    /** Recommended weight range in kg; empty when there is no recommendation. */
    private List<Double> normalWeightRange;
}