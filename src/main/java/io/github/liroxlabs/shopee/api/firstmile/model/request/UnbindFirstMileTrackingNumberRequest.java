package io.github.liroxlabs.shopee.api.firstmile.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.first_mile.unbind_first_mile_tracking_number}:
 * unbinds orders from a first-mile tracking number.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UnbindFirstMileTrackingNumberRequest {

    /** The first-mile tracking number to unbind the orders from. Required. */
    private String firstMileTrackingNumber;

    /** The orders to unbind (up to 50). Required. */
    private List<FirstMileOrderEntry> orderList;

    private UnbindFirstMileTrackingNumberRequest(
            String firstMileTrackingNumber,
            List<FirstMileOrderEntry> orderList) {
        this.firstMileTrackingNumber = firstMileTrackingNumber;
        this.orderList = orderList;
        validate();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("first_mile_tracking_number", firstMileTrackingNumber);
        m.put("order_list", orderList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (firstMileTrackingNumber == null || firstMileTrackingNumber.isEmpty()) {
            throw new IllegalArgumentException("firstMileTrackingNumber is required");
        }
        FirstMileValidate.orderList("orderList", orderList);
    }
}