# v2.logistics.batch_ship_order

method: POST  path: /api/v2/logistics/batch_ship_order

## Request Parameters

- order_list (object[]) REQUIRED
  desc: The list of order.
    - order_sn (string) REQUIRED
      sample: 201212DCXHJUIKJ
      desc: Shopee's unique identifier for an order. Limit 150.
    - package_number (string) REQUIRED
      desc: Shopee's unique identifier for the package under an order. You should't fill the field with empty string when there is't a package number.
- pickup (object) REQUIRED
  desc: Required parameter ONLY if GetParameterForInit returns "pickup" or if GetLogisticsInfo returns "pickup" under "info_needed" for the same order. Develo
    - address_id (int) REQUIRED
      desc: The identity of address. Retrieved from shopee.logistics.GetAddress.
    - pickup_time_id (string) REQUIRED
      desc: The pickup time id. Retrieved from shopee.logistics.GetTimeSlot.
    - tracking_number (string) REQUIRED
      desc: Need input this field when "tracking_number" is returned from "info_need". Please note that this tracking number is assigned by third-party shipping c
- dropoff (object) REQUIRED
  desc: Required parameter ONLY if GetParameterForInit returns "dropoff" or if GetLogisticsInfo returns "dropoff" under "info_needed" for the same order. Deve
    - branch_id (int) REQUIRED
      sample: 0
      desc: The identity of branch. Retrieved from shopee.logistics.GetBranch branch.
    - sender_real_name (string) REQUIRED
      desc: The real name of sender.
    - tracking_number (string) REQUIRED
      desc: Need input this field when "tracking_number" is returned from "info_need". Please note that this tracking number is assigned by third-party shipping c
- non_integrated (object) REQUIRED
  desc: Optional parameter when GetParameterForInit returns "non-integrated" or GetLogisticsInfo returns "non-integrated" under "info_needed".
    - tracking_number (string) REQUIRED
      desc: Optional parameter for non-integrated channel order. The tracking number assigned by the shipping carrier for item shipment.

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (object[]): Indicate warning message you should take care.
  order_sn (string): Shopee's unique identifier for an order.
  package_number (string): Shopee's unique identifier for the package under an order. You should't fill the field with empty string when there is't
response (object): 
  result_list (object[]): 
    order_sn (string): Shopee's unique identifier for an order.
    package_number (string): Shopee's unique identifier for the package under an order.
    fail_error (string): Indicate error type if one element hit error.
    fail_message (string): Indicate error details if one element hit error.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "3dad66f43b8447d282ae6da36626c6b7",
    "response": {
        "result_list": [
            {
                "order_sn": "201212DCXHJUIKJ"
            },
            {
                "order_sn": "201212CXHQWEIKD"
            }
        ]
    }
}
```
