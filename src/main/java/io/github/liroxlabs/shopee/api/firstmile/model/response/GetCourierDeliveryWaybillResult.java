package io.github.liroxlabs.shopee.api.firstmile.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.first_mile.get_courier_delivery_waybill}: the
 * waybills (shipping label urls) of the given binding ids.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCourierDeliveryWaybillResult {

    /** The waybill of each binding id. */
    private List<WaybillEntry> waybillList;

    public GetCourierDeliveryWaybillResult() {
    }

    /** The waybill of one binding id. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class WaybillEntry {

        /** The binding id. */
        private String bindingId;

        /** The shipping label url of the waybill. */
        private String shippingLabelUrl;

        public WaybillEntry() {
        }
    }
}