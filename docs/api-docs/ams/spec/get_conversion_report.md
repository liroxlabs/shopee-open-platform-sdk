# v2.ams.get_conversion_report

method: GET  path: /api/v2/ams/get_conversion_report

## Request Parameters

- page_no (int32) REQUIRED
  sample: 1
  desc: <p>Specifies the page number of data to return in the current call. Starting from 1. If data is more than one page, the page_no can be some entry to s
- page_size (int32) REQUIRED
  sample: 20
  desc: <p>Number of records returned per page, the maximum limit is 500, and page_no * page_size must be &lt;= 10000.</p>
- order_sn (string) REQUIRED
  sample: YSWVY8D7OU
  desc: <p>Unique identifier of the order.</p>
- affiliate_id (int64) REQUIRED
  sample: 11346460002
  desc: <p>ID of the affiliate who promoted the item.</p>
- item_id (int64) REQUIRED
  sample: 3903624400
  desc: <p>ID of the product purchased.</p>
- item_name (string) REQUIRED
  sample: item1
  desc: <p>Product's name.</p>
- l1_category_id (int64) REQUIRED
  sample: 104136
  desc: <p>Hierarchical product category classification. (L1 Category)</p>
- l2_category_id (int64) REQUIRED
  sample: 241360
  desc: <p>Hierarchical product category classification. (L2 category)</p>
- l3_category_id (int64) REQUIRED
  sample: 404136
  desc: <p>Hierarchical product category classification. (L3 Category)</p>
- order_status (string) REQUIRED
  sample: Unpaid
  desc: <p>Order Status. Applicable values:</p><p>Unpaid</p><p>Pending</p><p>Completed</p><p>Cancelled</p>
- verified_status (string) REQUIRED
  sample: Unverified
  desc: <p>Verified Status. Applicable values:</p><p>Unverified</p><p>Valid</p><p>Invalid</p>
- buyer_status (string) REQUIRED
  sample: New
  desc: <p>Buyer Status. Applicable values:</p><p>New</p><p>Existing</p>
- attr_campaign_id (int64) REQUIRED
  sample: 18017
  desc: <p>ID referencing the campaign rule applied.</p>
- campaign_partner (string) REQUIRED
  sample: auto.1
  desc: <p>Name/ID of campaign partner.</p>
- seller_campaign_type (string) REQUIRED
  sample: TargetCampaign
  desc: <p>Seller Campaign Type. Applicable values:</p><p>TargetCampaign</p><p>OpenCampaign</p><p>MCNCampaign</p>
- deduction_status (string) REQUIRED
  sample: PendingDeduction
  desc: <p>Deduction Status. Applicable values:</p><p>PendingDeduction</p><p>Deducted</p>
- deduction_method (string) REQUIRED
  sample: OrderEscrow
  desc: <p>Deduction Method. Applicable values:</p><p>OrderEscrow<br />SellerWallet<br />AutoAdjustment<br />SVSPaymentLink<br />OfflineSettlement<br />AMSCre
- place_order_time_start (timestamp) REQUIRED
  sample: 1753459200
  desc: <p>Start time (inclusive) of order placement, in timestamp format.</p>
- place_order_time_end (timestamp) REQUIRED
  sample: 1756051199
  desc: <p>End time (inclusive) of order placement, in timestamp format.</p>
- order_completed_time_start (timestamp) REQUIRED
  sample: 1753459200
  desc: <p>Start time (inclusive) of order completion, in timestamp format.</p>
- order_completed_time_end (timestamp) REQUIRED
  sample: 1756051199
  desc: <p>End time (inclusive) of order completion, in timestamp format.</p>
- conversion_completed_time_start (timestamp) REQUIRED
  sample: 1753459200
  desc: <p>Start time (inclusive) of final completion, in timestamp format.</p>
- conversion_completed_time_end (timestamp) REQUIRED
  sample: 1756051199
  desc: <p>End time (inclusive) of final completion, in timestamp format.</p>
- ams_deduction_time_start (timestamp) REQUIRED
  sample: 1753459200
  desc: <p>Start time (inclusive) of fee deduction, in timestamp format.</p>
- ams_deduction_time_end (timestamp) REQUIRED
  sample: 1756051199
  desc: <p>End time (inclusive) of fee deduction, in timestamp format.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Response payload containing result data.</p>
  list (object[]): <p>Array of order records. Each object contains order and commission details.</p>
    order_sn (string): <p>Unique identifier of the order.</p>
    order_status (string): <p>Current status of the order (e.g., Pending, Completed, Cancelled).</p>
    verified_status (string): <p>Verification status of the order (Unverified, Verified).</p>
    place_order_time (string): <p>Time when the order was placed.</p>
    order_completed_time (string): <p>Time when the order was marked as completed.</p>
    conversion_completed_time (string): <p>Time when the conversion (affiliate action) was completed.</p>
    affiliate_id (int64): <p>Unique identifier of the affiliate.</p>
    affiliate_name (string): <p>Shopee display name of the affiliate who promoted the item.</p>
    affiliate_username (string): <p>Affiliate's Shopee login username.</p>
    linked_mcn (string): <p>MCN (Multi-Channel Network) linked with the affiliate, if any.</p>
    order_brand_commission (string): <p>Commission (amount) for the whole order, paid by the seller.</p>
    channel (string): <p>Traffic channel or platform where the promotion took place.</p>
    order_type (string): <p>Type of order: Direct Order or Indirect Order.</p>
    buyer_status (string): <p>Buyer Status. Applicable values:&nbsp;</p><p>New</p><p>Existing</p>
    items (object[]): 
      item_id (int64): <p>Unique identifier of the item in the order.</p>
      item_name (string): <p>Name of the item in the order.</p>
      model_id (int64): <p>SKU/model identifier for the item.</p>
      l1_category_id (int64): <p>Level-1 global category id classification of the item.</p>
      l2_category_id (int64): <p>Level-2 global category id classification of the item.</p>
      l3_category_id (int64): <p>Level-3 global category id classification of the item.</p>
      promotion_id (string): <p>Identifier of the promotion campaign linked to the order.</p>
      price (int64): <p>Item price in cents (or smallest currency unit).</p>
      qty (int64): <p>Quantity of the item purchased.</p>
      seller_campaign_type (string): <p>Type of seller campaign:<br />1. Seller Open Campaign – Open to all affiliates.<br />2. Seller Target Campaign – Rest
      attr_campaign_id (int64): <p>Campaign attribute ID associated with the order.</p>
      purchase_value (int64): <p>Total purchase value of the order in cents (or smallest currency unit).</p>
      refund_amount (string): <p>Amount refunded for the order.</p>
      item_brand_commission (string): <p>Commission (amount) for the item, paid by the seller.</p>
      item_brand_commission_rate_to_affiliate (string): <p>Commission rate allocated to the affiliate for the item.</p>
      item_brand_commission_to_affiliate (string): <p>Commission (amount) allocated to the affiliate for the item.</p>
      item_brand_commission_rate_to_mcn (string): <p>Commission rate allocated to the MCN for the item.</p>
      item_brand_commission_to_mcn (string): <p>Commission (amount) allocated to the MCN for the item.</p>
      seller_service_fee_rate (string): <p>Seller service fee rate applied to the item.</p>
      seller_service_fee (string): <p>Seller service fee amount charged for the item.seller_service_fee = item_brand_commission *  seller_service_fee_rate<
    campaign_partner (string): <p>Partner identifier for the campaign.</p>
  total_count (int64): <p>Total number of entities that match the condition.</p>
  has_more (boolean): <p>This is to indicate whether the list is more than one page. If this value is true, you may want to continue to check 

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "b937c04e554847789cbf3fe33a0ad5f1",
    "response": {
        "list": [
            {
                "order_sn": "YSWVY8D7OU",
                "order_status": "Pending",
                "verified_status": "Unverified",
                "place_order_time": "2025/8/10 15:36:22",
                "order_completed_time": "2025/8/10 13:10:00",
                "conversion_completed_time": "2025/8/9 17:38:54",
                "affiliate_id": 11393990003,
                "affiliate_name": "Yoyi popup",
                "affiliate_username": "yiyi.test.0206.19",
                "linked_mcn": "auto.id.108",
                "order_brand_commission": "2999.7",
                "channel": "Telegram",
                "order_type": "Direct Order",
                "buyer_status": "Existing",
                "items": [
                    {
                        "item_id": 3903624400,
                        "item_name": "item1",
                        "model_id": 1232348722,
                        "l1_category_id": 104136,
                        "l2_category_id": 204136,
                        "l3_category_id": 404136,
                        "promotion_id": "36262963_0_0",
                        "price": 9090,
                        "qty": 1,
                        "seller_campaign_type": "Seller Open Campaign",
                        "attr_campaign_id": 1130273167000412,
                        "purchase_value": 9099,
                        "refund_amount": "50",
                        "item_brand_commission": "899.91",
                        "item_brand_commission_rate_to_affiliate": "10%",
                        "item_brand_commission_to_affiliate": "899.91",
                        "item_brand_commission_rate_to_mcn": "33%",
                        "item_brand_commission_to_mcn": "2999.7",
                        "seller_service_fee_rate": "14%",
                        "seller_service_fee": "125.98"
                    }
                ],
                "campaign_partner": "testid.mcn.0"
            }
        ],
        "total_count": 345,
        "has_more": true
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/get_conversion_report?access_token=access_token&affiliate_id=11346460002&ams_deduction_time_end=1756051199&ams_deduction_time_start=1753459200&attr_campaign_id=18017&buyer_status=New&campaign_partner=auto.1&conversion_completed_time_end=1756051199&conversion_completed_time_start=1753459200&deduction_method=OrderEscrow&deduction_status=PendingDeduction&item_id=3903624400&item_name=item1&l1_category_id=104136&l2_category_id=241360&l3_category_id=404136&order_completed_time_end=1756051199&order_completed_time_start=1753459200&order_sn=YSWVY8D7OU&order_status=Unpaid&page_no=1&page_size=20&partner_id=partner_id&place_order_time_end=1756051199&place_order_time_start=1753459200&seller_campaign_type=TargetCampaign&shop_id=shop_id&sign=sign&timestamp=timestamp&verified_status=Unverified")
.asString();
```
