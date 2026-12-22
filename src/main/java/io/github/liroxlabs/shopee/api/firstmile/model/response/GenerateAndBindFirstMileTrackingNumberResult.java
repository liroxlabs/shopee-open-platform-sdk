package io.github.liroxlabs.shopee.api.firstmile.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.first_mile.generate_and_bind_first_mile_tracking_number}:
 * the generated binding id with the success / fail order lists.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GenerateAndBindFirstMileTrackingNumberResult {

    /** The binding id of the generated courier delivery tracking number. */
    private String bindingId;

    /** The orders that were bound successfully. */
    private List<FirstMileOrderRefEntry> successList;

    /** The orders that failed to bind, with the error details. */
    private List<FirstMileOrderFailEntry> failList;

}