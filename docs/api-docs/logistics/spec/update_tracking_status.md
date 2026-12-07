# v2.logistics.update_tracking_status

method: POST  path: /api/v2/logistics/update_tracking_status

## Request Parameters

- order_sn (string) REQUIRED
  sample: 201212DCXHJUIKJ
  desc: <p>Shopee's unique identifier for an order.<br /></p>
- tracking_number (string) REQUIRED
  sample: 1234567890
  desc: <p>Order tracking number, might help seller to identify his order on the tracking_URL.</p><p>Can only be sent when updating logistics_status to "logis
- tracking_url (string) REQUIRED
  sample: https://tracking_url_order_201212DCXHJUIKJ
  desc: <p>Website's URL for order tracking&nbsp;with maximum length of 2048 characters.</p><p>Can only be sent when updating logistics_status to "logistic_pi
- logistics_status (string) REQUIRED
  sample: logistics_pickup_done
  desc: <p>Order status update support:</p><p>- logistics_pickup_done</p><p>- logistics_delivery_done</p><p>- logistics_delivery_failed<br /></p>
- failed_reason (string) REQUIRED
  sample: buyer_unreachable
  desc: <p>Only required when updating logistics_status to "logistics_delivery_failed". Only required for BR Instant Delivery channel (logistics_channel_id: 9

## Response Parameters

request_id (string): <p>API request identifier<br /></p>
error (string): <p>Error code<br /></p>
message (string): <p>Error message<br /></p>
warning (string): 
response (object): <p>Response body<br /></p>
  update_result (string): <p>Update results:</p><p>- succeed</p><p>- failed</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "e9b086380a7dcdc408cb5ebe2cf38041",
    "response": {
        "update_result": "succeed"
    }
}
```
