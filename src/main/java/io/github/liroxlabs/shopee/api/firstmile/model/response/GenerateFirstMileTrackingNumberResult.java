package io.github.liroxlabs.shopee.api.firstmile.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.first_mile.generate_first_mile_tracking_number}:
 * the generated first-mile tracking numbers.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GenerateFirstMileTrackingNumberResult {

    /** The list of generated first-mile tracking numbers. */
    private List<String> firstMileTrackingNumberList;

    public GenerateFirstMileTrackingNumberResult(List<String> firstMileTrackingNumberList) {
        this.firstMileTrackingNumberList = firstMileTrackingNumberList;
    }
}