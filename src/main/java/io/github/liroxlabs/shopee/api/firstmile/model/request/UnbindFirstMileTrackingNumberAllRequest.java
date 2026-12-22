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
 * Request of {@code v2.first_mile.unbind_first_mile_tracking_number_all}:
 * unbinds orders from whatever first-mile tracking number / binding id they
 * are currently bound to.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UnbindFirstMileTrackingNumberAllRequest {

    /** The orders to unbind (up to 50). Required. */
    private List<FirstMileOrderEntry> orderList;

    private UnbindFirstMileTrackingNumberAllRequest(List<FirstMileOrderEntry> orderList) {
        this.orderList = orderList;
        validate();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("order_list", orderList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        FirstMileValidate.orderList("orderList", orderList);
    }
}