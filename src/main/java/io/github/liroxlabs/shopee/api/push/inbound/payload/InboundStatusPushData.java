package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code inbound_status_push}
 * (mechanism code {@code 21}, Consignment Service Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/20">push-mechanism/20</a>.
 * Notifies that an inbound shipment's status changed. The doc sample is
 * truncated in the source documentation; fields follow the Push Parameters
 * table (test fixtures are synthetic).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class InboundStatusPushData {

    /** Inbound id. */
    private String inboundId;

    /** Inbound status, e.g. "InboundStatusInTransit", "InboundStatusReceived". */
    private String inboundStatus;
}