package io.github.liroxlabs.shopee.api.firstmile.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.first_mile.generate_first_mile_tracking_number}:
 * generates first-mile tracking numbers for a declare day.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GenerateFirstMileTrackingNumberRequest {

    /** Maximum numbers generatable per declaration day. */
    public static final int MAX_QUANTITY_PER_DAY = 20;

    /** The declare date (YYYY-MM-DD). Required. */
    private String declareDate;

    /** Number of tracking numbers to generate (up to 20 per day). */
    private Integer quantity;

    private GenerateFirstMileTrackingNumberRequest(String declareDate, Integer quantity) {
        this.declareDate = declareDate;
        this.quantity = quantity;
        validate();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("declare_date", declareDate);
        if (quantity != null) {
            m.put("quantity", quantity);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        FirstMileValidate.date("declareDate", declareDate);
        if (quantity != null
                && (quantity < 1 || quantity > MAX_QUANTITY_PER_DAY)) {
            throw new IllegalArgumentException("quantity must be 1-"
                    + MAX_QUANTITY_PER_DAY + ": " + quantity);
        }
    }
}