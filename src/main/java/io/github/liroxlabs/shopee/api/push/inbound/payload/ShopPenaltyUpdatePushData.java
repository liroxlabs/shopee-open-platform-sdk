package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code shop_penalty_update_push}
 * (mechanism code {@code 28}, Shopee Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/31">push-mechanism/31</a>.
 * Reports penalty point and tier changes; exactly one of the three
 * {@code *_data} objects is populated per event, selected by {@link #actionType}.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ShopPenaltyUpdatePushData {

    /** Change action type selecting which detail object is populated. */
    private Integer actionType;

    /** Details when penalty points were issued. */
    private PointsIssuedData pointsIssuedData;

    /** Details when penalty points were removed. */
    private PointsRemovedData pointsRemovedData;

    /** Details when the shop tier changed. */
    private TierUpdateData tierUpdateData;

    /** Change time in epoch seconds. */
    private Long updateTime;

    /** Penalty points issued detail. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PointsIssuedData {

        public PointsIssuedData() {
        }

        /** Number of points issued. */
        private Integer issuedPoints;

        /** Violation type that caused the points. */
        private Integer violationType;
    }

    /** Penalty points removed detail. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PointsRemovedData {

        public PointsRemovedData() {
        }

        /** Number of points removed. */
        private Integer removedPoints;

        /** Violation type the removed points belonged to. */
        private Integer violationType;

        /** Removal reason. */
        private Integer removedReason;
    }

    /** Shop tier change detail. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TierUpdateData {

        public TierUpdateData() {
        }

        /** Tier before the change. */
        private Integer oldTier;

        /** Tier after the change. */
        private Integer newTier;
    }
}