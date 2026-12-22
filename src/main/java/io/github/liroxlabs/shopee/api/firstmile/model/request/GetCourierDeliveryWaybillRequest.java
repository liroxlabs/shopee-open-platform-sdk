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
 * Request of {@code v2.first_mile.get_courier_delivery_waybill}: the
 * waybills (shipping label urls) of the given courier delivery binding ids
 * (up to 50 per call).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCourierDeliveryWaybillRequest {

    /** Maximum binding ids per call. */
    public static final int MAX_ENTRIES = 50;

    /** The binding ids of the waybills. Required. */
    private List<String> bindingIdList;

    private GetCourierDeliveryWaybillRequest(List<String> bindingIdList) {
        this.bindingIdList = bindingIdList;
        validate();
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
}