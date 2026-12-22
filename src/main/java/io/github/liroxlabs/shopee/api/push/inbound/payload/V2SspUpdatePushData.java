package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Inbound push payload for {@code v2.ssp_update_push}
 * (mechanism code {@code 48}, Product Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/45">push-mechanism/45</a>.
 * Reports supplier stock plan (SSP) changes. This topic's documentation lists
 * no nested {@code data} object: the payload fields below sit directly under
 * the standard envelope's {@code data} node. Test fixtures are synthetic
 * (the doc sample is truncated in the source documentation).
 *
 * <p>{@code event_type} values follow the platform's
 * {@code SSP_UPDATE_EVENT_TYPE_*} enum (0..10).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class V2SspUpdatePushData {

    /** Update event type (SSP_UPDATE_EVENT_TYPE_* enum value 0..10). */
    private Integer eventType;

    /** Item id the SSP update belongs to. */
    private Long itemId;

    /** Model-to-SSP pair changes. */
    private List<ModelCsspPair> modelCsspPairs;

    /** One model / CSSP / SSP id pair. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ModelCsspPair {

        public ModelCsspPair() {
        }

        /** Model id. */
        private Long modelId;

        /** CSSP id. */
        private Long csspId;

        /** SSP id. */
        private Long sspId;
    }
}