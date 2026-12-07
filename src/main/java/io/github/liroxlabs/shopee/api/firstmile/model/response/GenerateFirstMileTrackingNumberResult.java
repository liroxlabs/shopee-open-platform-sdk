package io.github.liroxlabs.shopee.api.firstmile.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.first_mile.generate_first_mile_tracking_number}:
 * the generated first-mile tracking numbers.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GenerateFirstMileTrackingNumberResult {

    /** The list of generated first-mile tracking numbers. */
    private List<String> firstMileTrackingNumberList;

    public GenerateFirstMileTrackingNumberResult() {
    }

    public GenerateFirstMileTrackingNumberResult(List<String> firstMileTrackingNumberList) {
        this.firstMileTrackingNumberList = firstMileTrackingNumberList;
    }
}