package io.github.liroxlabs.shopee.api.firstmile.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.first_mile.get_courier_delivery_waybill}: the
 * waybills (shipping label urls) of the given courier delivery binding ids
 * (up to 50 per call).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCourierDeliveryWaybillRequest {

    /** Maximum binding ids per call. */
    public static final int MAX_ENTRIES = 50;

    /** The binding ids of the waybills. Required. */
    private List<String> bindingIdList;

    private GetCourierDeliveryWaybillRequest(Builder b) {
        this.bindingIdList = b.bindingIdList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("binding_id_list", bindingIdList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        FirstMileValidate.idList("bindingIdList", bindingIdList, MAX_ENTRIES);
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private List<String> bindingIdList;

        public Builder bindingIdList(List<String> bindingIdList) {
            this.bindingIdList = bindingIdList;
            return this;
        }

        public GetCourierDeliveryWaybillRequest build() {
            GetCourierDeliveryWaybillRequest request =
                    new GetCourierDeliveryWaybillRequest(this);
            request.validate();
            return request;
        }
    }
}