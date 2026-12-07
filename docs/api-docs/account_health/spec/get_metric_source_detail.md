# v2.account_health.get_metric_source_detail

method: GET  path: /api/v2/account_health/get_metric_source_detail

## Request Parameters

- metric_id (int64) REQUIRED
  sample: 1
  desc: <p>ID of metric. Supported values:&nbsp;</p><p>1: Late Shipment Rate (All Channels)</p><p>3:&nbsp;Non-Fulfilment Rate (All Channels)</p><p>4:&nbsp;Pre
- page_no (int32) REQUIRED
  sample: 1
  desc: <p>Specifies the page number of data to return in the current call. Starting from 1. if data is more than one page, the page_no can be some entry to s
- page_size (int32) REQUIRED
  sample: 10
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  metric_id (int64): <p>ID of metric.</p>
  nfr_order_list (object[]): <p>Affected Orders for Non-fulfilment Rate.</p><p><br /></p><p>Supported metric_id:&nbsp;</p><p>3:&nbsp;Non-Fulfilment R
    order_sn (string): <p>Order SN.</p>
    non_fulfillment_type (int32): <p>Non-fulfilment type. Applicable values:&nbsp;<br /></p><p>1: System Cancellation</p><p>2: Seller Cancellation</p><p>3
    detailed_reason (int32): <p>Reason. Applicable values:&nbsp;</p><p>1001: Return Refund</p><p>1002: Parcel Split Cancellation</p><p>1003: First Mi
  cancellation_order_list (object[]): <p>Affected Orders for Cancellation Rate.&nbsp;</p><p><br /></p><p>Supported metric_id:&nbsp;</p><p>42:&nbsp;Cancellatio
    order_sn (string): <p>Order SN.</p>
    cancellation_type (int32): <p>Cancellation Type.&nbsp;Applicable values:&nbsp;</p><p>1: System Cancellation</p><p>2: Seller Cancellation<br /></p>
    detailed_reason (int32): <p>Reason. Applicable values:&nbsp;</p><p>1001: Return Refund</p><p>1002: Parcel Split Cancellation</p><p>1003: First Mi
  return_refund_order_list (object[]): <p>Affected Orders for Return-refund Rate.</p><p><br /></p><p>Supported metric_id:&nbsp;</p><p>43:&nbsp;Return-refund Ra
    order_sn (string): <p>Order SN.</p>
    detailed_reason (int32): <p>Reason. Applicable values:&nbsp;</p><p>1001: Return Refund</p><p>1002: Parcel Split Cancellation</p><p>1003: First Mi
  lsr_order_list (object[]): <p>Affected Orders for Late Shipment Rate.</p><p><br /></p><p>Supported metric_id:&nbsp;</p><p>1:&nbsp;Late Shipment Rat
    order_sn (string): <p>Order SN.</p>
    shipping_deadline (timestamp): <p>Ship by date.</p>
    actual_shipping_time (timestamp): <p>Seller arrange shipment time.</p>
    late_by_days (int64): <p>Late-by Days.</p>
    actual_pick_up_time (timestamp): <p>Courier actual pick up time.</p>
    shipping_channel (string): <p>Logistics Company.</p>
    first_mile_type (string): <p>First mile shipping type. Applicable values:</p><p>Pickup</p><p>Drop off</p>
    diagnosis_scenario (string[]): <p>Diagnosis of the issue.</p>
  fhr_order_list (object[]): <p>Affected Orders for Fast Handover Rate.</p><p><br /></p><p>Supported metric_id:&nbsp;</p><p>25:&nbsp;Fast Handover Ra
    order_sn (string): <p>Order SN.</p>
    parcel_id (int64): <p>Parcel ID.</p>
    parcel_display_id (string): <p>Display Parcel ID.</p>
    confirm_time (timestamp): <p>Confirmed Date.</p>
    handover_deadline (timestamp): <p>Handover Deadline.<br /></p>
    fast_handover_due_date (timestamp): <p>Fast Handover Due Date.</p>
    arrange_pick_up_time (timestamp): <p>Seller arrange pick up time.</p>
    handover_time (timestamp): <p>Parcel drop off / pickup time.<br /></p>
    shipping_channel (string): <p>Logistics Company.</p>
    first_mile_type (string): <p>First mile shipping type. Applicable values:</p><p>Pickup</p><p>Drop off</p>
    first_mile_tracking_no (string): <p>First Mile Tracking No.</p>
    diagnosis_scenario (string[]): <p>Diagnosis of the issue.</p>
  opfr_day_detail_data_list (object[]): <p>Relevant Violations for OPFR Violation Value.</p><p><br /></p><p>Supported metric_id:&nbsp;</p><p>28:&nbsp;On-time Pi
    date (string): <p>Date.</p>
    scheduled_pickup_num (int32): <p>Number of scheduled pickups.<br /></p>
    failed_pickup_num (int32): <p>Number of failed pickups.<br /></p>
    opfr (int32): <p>OPFR.<br /></p>
    target (string): <p>Target.</p>
  violation_listing_list (object[]): <p>Relevant Listings for Severe Listing Violations and Other Listing Violations.</p><p><br /></p><p>Supported metric_id:
    item_id (int64): <p>Item ID.</p>
    detailed_reason (int32): <p>Reason. Applicable values:&nbsp;</p><p>1: Prohibited</p><p>2: Counterfeit</p><p>3: Spam</p><p>4: Inappropriate Image<
    update_time (timestamp): <p>Updated on.</p>
  pre_order_listing_violation_data_list (object[]): <p>Relevant Listings for Days of Pre-order Listing Violation.</p><p><br /></p><p>Supported metric_id:&nbsp;</p><p>15:&nb
    date (string): <p>Date.</p>
    live_listing_count (int64): <p>Number of Live Listings.<br /></p>
    pre_order_listing_count (int32): <p>Number of pre-order Listings.<br /></p>
    pre_order_listing_rate (int32): <p>Pre-order Listing %.<br /></p>
    target (string): <p>Target.<br /></p>
  pre_order_listing_list (object[]): <p>Relevant Listings for Pre-order Listing.</p><p><br /></p><p>Supported metric_id:&nbsp;</p><p>12:&nbsp;Pre-order Listi
    item_id (int64): <p>Item ID.</p>
    current_pre_order_status (int32): <p>Current Pre-order Status. Applicable values:&nbsp;</p><p>1: Yes</p><p>2: No<br /></p>
  sdd_listing_list (object[]): <p>Relevant Listings for % SDD Listings.</p><p><br /></p><p>Supported metric_id:&nbsp;</p><p>96: % SDD Listings.</p>
    item_id (int64): <p>Item ID.</p>
    current_sdd_status (int32): <p>Current SDD Status. Applicable values:&nbsp;</p><p>1: Yes</p><p>0: No</p>
  ndd_listing_list (object[]): <p>Relevant Listings for % NDD Listings.</p><p><br /></p><p>Supported metric_id:&nbsp;</p><p>97: % NDD Listings.</p>
    item_id (int64): <p>Item ID.</p>
    current_ndd_status (int32): <p>Current NDD Status. Applicable values:&nbsp;</p><p>1: Yes</p><p>0: No</p>
  apt_order_list (object[]): <p>Affected Parcels for Preparation Time.</p><p><br /></p><p>Supported metric_id:&nbsp;</p><p>4:&nbsp;Preparation Time</
    order_sn (string): <p>Order SN.</p>
    order_create_time (timestamp): <p>Order Paid Time.</p>
    arrange_pick_up_time (timestamp): <p>Seller arrange pick up time.</p>
    actual_pick_up_time (timestamp): <p>Courier actual pick up time.</p>
    preparation_days (float): <p>Preparation Days.</p>
    shipping_channel (string): <p>Logistics Company.</p>
    first_mile_type (string): <p>First mile shipping type. Applicable values:</p><p>Pickup</p><p>Drop off</p>
    first_mile_tracking_no (string): <p>First Mile Tracking No.</p>
  hd_listing_list (object): <p>Relevant Listings for % HD Listings and % HD Free Shipping Enabled.</p><p><br /></p><p>Supported metric_id:&nbsp;</p>
    item_id (int64): <p>Item ID.</p>
    current_status (int32): <p>For 2030: % HD Listings, it refer to Current HD Status.</p><p>For 2031: % HD Free Shipping Enabled, it refer to Free 
  saturday_shipment_list (object[]): <p>Affected Parcels for Saturday Shipment</p><p><br />Supported metric_id:<br />2032: Saturday Shipment</p>
    order_sn (string): <p>Order SN.</p>
    order_create_time (timestamp): <p>Order Paid Time.</p>
    arrange_pick_up_time (timestamp): <p>Seller arrange pick up time.</p>
    actual_pick_up_time (timestamp): <p>Courier actual pick up time.</p>
    preparation_days (float): <p>Preparation Days.</p>
    shipping_channel (string): <p>Logistics Company.</p>
    first_mile_type (string): <p>First mile shipping type. Applicable values:</p><p>Pickup</p><p>Drop off</p>
    first_mile_tracking_no (string): <p>First Mile Tracking No.</p>
  otdr_order_list (object[]): 
    order_id (string): <p>Order ID.</p>
    order_sn (string): <p>Order SN.</p>
    paid_time (timestamp): <p>Order Paid Time.</p>
    estimated_delivery_date (timestamp): <p>Estimated delivery date</p>
    actual_pick_up_time (timestamp): <p>Actual pick up time</p>
    real_delivery_time (timestamp): <p>Real delivery time</p>
    difference_between_edd_rdt (string): <p>Difference days between estimated delivery date and real delivery time</p>
  total_count (int32): <p>Total number of Affected Orders or Relevant Listings.</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "e3e3e7f325439861d492269eb3785901:010002a0b7410e5c:0000005427c9774e",
    "response": {
        "lsr_order_list": [
            {
                "actual_shipping_time": 1729735946,
                "late_by_days": 9,
                "order_sn": "220809NFRFE424",
                "shipping_deadline": 1728933145
            },
            {
                "actual_shipping_time": 1729737070,
                "late_by_days": 4,
                "order_sn": "220809NFQ2M26U",
                "shipping_deadline": 1729366269
            },
            {
                "actual_shipping_time": 1729737718,
                "late_by_days": 2,
                "order_sn": "220809NF6K7TGD",
                "shipping_deadline": 1729539717
            },
            {
                "actual_shipping_time": 1729651353,
                "late_by_days": 2,
                "order_sn": "220809NFS5C3EP",
                "shipping_deadline": 1729453352
            },
            {
                "actual_shipping_time": 1729565201,
                "late_by_days": 10,
                "order_sn": "220809NFGRE4A6",
                "shipping_deadline": 1728676000
            },
            {
                "actual_shipping_time": 1729654127,
                "late_by_days": 9,
                "order_sn": "220809NFTG9CEW",
                "shipping_deadline": 1728851326
            },
            {
                "actual_shipping_time": 1729654181,
                "late_by_days": 2,
                "order_sn": "220809NFFEFF12",
                "shipping_deadline": 1729456180
            },
            {
                "actual_shipping_time": 1729568025,
                "late_by_days": 2,
                "order_sn": "220809NF801W6F",
                "shipping_deadline": 1729370024
            },
            {
                "actual_shipping_time": 1729741935,
                "late_by_days": 2,
                "order_sn": "220809NFJV4X01",
                "shipping_deadline": 1729543934
            },
            {
                "actual_shipping_time": 1729743050,
                "late_by_days": 1,
                "order_sn": "220809NFKJ2W9J",
                "shipping_deadline": 1729631449
            }
        ],
        "metrics_id": 1,
        "total_count": 13
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/account_health/get_metric_source_detail?access_token=access_token&metric_id=1&page_no=1&page_size=10&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
