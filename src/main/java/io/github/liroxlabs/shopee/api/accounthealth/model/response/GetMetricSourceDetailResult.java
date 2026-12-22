package io.github.liroxlabs.shopee.api.accounthealth.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.account_health.get_metric_source_detail}
 * ({@code GET /api/v2/account_health/get_metric_source_detail}).
 *
 * <p>Only the order/listing lists relevant to the queried
 * {@code metric_id} are returned. The doc sample carries the id under
 * the wire key {@code metrics_id}; both keys are mapped.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMetricSourceDetailResult {

    /** ID of the metric (wire key metric_id). */
    private Long metricId;

    /** ID of the metric (doc sample wire key metrics_id). */
    private Long metricsId;

    /** Total number of affected orders/listings of the metric. */
    private Integer totalCount;

    /** Affected orders for Non-fulfilment Rate (metric_id 3, 4). */
    private List<NfrOrderEntry> nfrOrderList;

    /** Affected orders for Cancellation Rate (metric_id 42). */
    private List<CancellationOrderEntry> cancellationOrderList;

    /** Affected orders for Return-refund Rate (metric_id 43). */
    private List<ReturnRefundOrderEntry> returnRefundOrderList;

    /** Affected orders for Late Shipment Rate (metric_id 1). */
    private List<LsrOrderEntry> lsrOrderList;

    /** Affected orders for Fast Handover Rate (metric_id 25). */
    private List<FhrOrderEntry> fhrOrderList;

    /** Daily details for Order Preparing Failure Rate (metric_id 28). */
    private List<OpfrDayDetailEntry> opfrDayDetailDataList;

    /** Violated listings (metric_id 45, 46). */
    private List<ViolationListingEntry> violationListingList;

    /** Daily pre-order rate of violation (metric_id 47). */
    private List<PreOrderViolationEntry> preOrderListingViolationDataList;

    /** Listings of Pre-order Violation (metric_id 47). */
    private List<PreOrderListingEntry> preOrderListingList;

    /** Listings of Seller Delivery Delay (metric_id 49). */
    private List<SddListingEntry> sddListingList;

    /** Listings of No Delivery Date (metric_id 50). */
    private List<NddListingEntry> nddListingList;

    /** Affected orders for Arrange Pick-up Time (metric_id 107). */
    private List<ArrangementOrderEntry> aptOrderList;

    /** Listings of High-order-rate (metric_id 56). */
    private List<HdListingEntry> hdListingList;

    /** Affected orders for Saturday Shipment (metric_id 61). */
    private List<ArrangementOrderEntry> saturdayShipmentList;

    /** Affected orders for On-time Delivery Rate (metric_id 145). */
    private List<OtdrOrderEntry> otdrOrderList;

    /** One affected order of the Non-fulfilment Rate. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class NfrOrderEntry {

        private String orderSn;

        /** 1 = System Cancellation, 2 = Seller Cancellation, 3 = Buyer Cancellation. */
        private Integer nonFulfillmentType;

        /** The detailed reason code. */
        private Integer detailedReason;
    }

    /** One affected order of the Cancellation Rate. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CancellationOrderEntry {

        private String orderSn;

        /** 1 = System Cancellation, 2 = Seller Cancellation. */
        private Integer cancellationType;

        private Integer detailedReason;
    }

    /** One affected order of the Return-refund Rate. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ReturnRefundOrderEntry {

        private String orderSn;

        private Integer detailedReason;
    }

    /** One affected order of the Late Shipment Rate. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class LsrOrderEntry {

        private String orderSn;

        private Long shippingDeadline;

        private Long actualShippingTime;

        /** Late-by days. */
        private Long lateByDays;

        private Long actualPickUpTime;

        /** The logistics company. */
        private String shippingChannel;

        /** Pickup / Drop off. */
        private String firstMileType;

        /** Diagnosis of the issue. */
        private List<String> diagnosisScenario;
    }

    /** One affected order of the Fast Handover Rate. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class FhrOrderEntry {

        private String orderSn;

        private Long parcelId;

        private String parcelDisplayId;

        private Long confirmTime;

        private Long handoverDeadline;

        private Long fastHandoverDueDate;

        private Long arrangePickUpTime;

        /** Parcel drop off / pickup time. */
        private Long handoverTime;

        private String shippingChannel;

        private String firstMileType;

        private String firstMileTrackingNo;

        private List<String> diagnosisScenario;
    }

    /** One day of the Order Preparing Failure Rate. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class OpfrDayDetailEntry {

        private String date;

        private Integer scheduledPickupNum;

        private Integer failedPickupNum;

        /** The order preparing failure rate of the day. */
        private Double opfr;

        private Double target;
    }

    /** One violated listing. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ViolationListingEntry {

        private Long itemId;

        private Integer detailedReason;

        private Long updateTime;
    }

    /** Daily pre-order rate of violation. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PreOrderViolationEntry {

        private String date;

        private Integer liveListingCount;

        private Integer preOrderListingCount;

        private Double preOrderListingRate;

        private Double target;
    }

    /** One listing of the Pre-order Violation. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PreOrderListingEntry {

        private Long itemId;

        private Integer currentPreOrderStatus;
    }

    /** One listing of the Seller Delivery Delay. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SddListingEntry {

        private Long itemId;

        private Integer currentSddStatus;
    }

    /** One listing of the No Delivery Date. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class NddListingEntry {

        private Long itemId;

        private Integer currentNddStatus;
    }

    /** One affected order of the Arrange Pick-up Time / Saturday Shipment. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ArrangementOrderEntry {

        private String orderSn;

        private Long orderCreateTime;

        private Long arrangePickUpTime;

        private Long actualPickUpTime;

        /** The preparation days of the order. */
        private Long preparationDays;

        private String shippingChannel;

        private String firstMileType;

        private String firstMileTrackingNo;
    }

    /** One listing of the High-order-rate. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class HdListingEntry {

        private Long itemId;

        private Integer currentStatus;
    }

    /** One affected order of the On-time Delivery Rate. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class OtdrOrderEntry {

        private Long orderId;

        private String orderSn;

        private Long paidTime;

        private Long estimatedDeliveryDate;

        private Long actualPickUpTime;

        /** The actual delivery time of the order. */
        private Long realDeliveryTime;

        /** The difference (in seconds) between EDD and actual delivery time. */
        private Long differenceBetweenEddRdt;
    }
}