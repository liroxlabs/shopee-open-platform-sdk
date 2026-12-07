package io.github.liroxlabs.shopee.api.firstmile.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.first_mile.unbind_first_mile_tracking_number_all}:
 * unbinds orders from whatever first-mile tracking number / binding id they
 * are currently bound to.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UnbindFirstMileTrackingNumberAllRequest {

    /** The orders to unbind (up to 50). Required. */
    private List<FirstMileOrderEntry> orderList;

    private UnbindFirstMileTrackingNumberAllRequest(Builder b) {
        this.orderList = b.orderList;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private List<FirstMileOrderEntry> orderList;

        public Builder orderList(List<FirstMileOrderEntry> orderList) {
            this.orderList = orderList;
            return this;
        }

        public UnbindFirstMileTrackingNumberAllRequest build() {
            UnbindFirstMileTrackingNumberAllRequest request =
                    new UnbindFirstMileTrackingNumberAllRequest(this);
            request.validate();
            return request;
        }
    }
}