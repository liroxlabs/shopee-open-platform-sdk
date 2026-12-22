package io.github.liroxlabs.shopee.api.firstmile.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.first_mile.get_courier_delivery_waybill}: the
 * waybills (shipping label urls) of the given binding ids.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCourierDeliveryWaybillResult {

    /** The waybill of each binding id. */
    private List<WaybillEntry> waybillList;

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