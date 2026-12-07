# v2.account_health.get_late_orders

method: GET  path: /api/v2/account_health/get_late_orders

## Request Parameters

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
  late_order_list (object[]): <p>Late Orders.</p>
    order_sn (string): <p>Order SN.</p>
    shipping_deadline (timestamp): <p>Shipping Deadline of this order.</p>
    late_by_days (int32): <p>Late-by Days of this order.</p>
  total_count (int32): <p>Total number of late orders.<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "e3e3e7f32549cec1ed79152920795b01:0100029e3921e1ec:000000f2bd9ada23",
    "response": {
        "late_order_list": [
            {
                "late_by_days": 1,
                "order_sn": "220809NFFEFF12",
                "shipping_deadline": 1660211779
            },
            {
                "late_by_days": 1,
                "order_sn": "220809NF5W9WT1",
                "shipping_deadline": 1660297860
            },
            {
                "late_by_days": 1,
                "order_sn": "220809NF57C0G7",
                "shipping_deadline": 1660297837
            },
            {
                "late_by_days": 1,
                "order_sn": "220809NF4HDXGV",
                "shipping_deadline": 1660297814
            },
            {
                "late_by_days": 1,
                "order_sn": "220809NEJN7FC3",
                "shipping_deadline": 1660210813
            },
            {
                "late_by_days": 1,
                "order_sn": "220809NDKMEGXD",
                "shipping_deadline": 1660209773
            },
            {
                "late_by_days": 1,
                "order_sn": "220728M3MWKHMF",
                "shipping_deadline": 1659164718
            },
            {
                "late_by_days": 1,
                "order_sn": "220728M3J8QMB9",
                "shipping_deadline": 1659164629
            },
            {
                "late_by_days": 1,
                "order_sn": "220728M3ER6JFB",
                "shipping_deadline": 1659164512
            },
            {
                "late_by_days": 1,
                "order_sn": "220728M3ARD35J",
                "shipping_deadline": 1659164377
            }
        ],
        "total_count": 19
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/account_health/get_late_orders?access_token=access_token&page_no=1&page_size=10&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
