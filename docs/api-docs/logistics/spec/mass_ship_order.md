# v2.logistics.mass_ship_order

method: POST  path: /api/v2/logistics/mass_ship_order

## Request Parameters

- logistics_channel_id (int64) REQUIRED
  sample: 50021
  desc: <p><font color="#c24f4a">The API can only batch arrange shipment for multiple packages under the same product_location_id and same logistics_channel_i
- product_location_id (string) REQUIRED
  desc: <p><font color="#c24f4a">The API can only batch arrange shipment for multiple packages under the same product_location_id and same logistics_channel_i
- package_list (object[]) REQUIRED
  desc: <p>The list of packages you want to arrange shipment. limit [1, 50].</p>
    - package_number (string) REQUIRED
      desc: <p>Shopee's unique identifier for the package under an order. You should't fill the field with empty string when there is't a package number.</p>
- pickup (object) REQUIRED
  desc: <p>Required parameter ONLY if GetParameterForInit returns "pickup" or if GetLogisticsInfo returns "pickup" under "info_needed" for the same order. Dev
    - address_id (int64) REQUIRED
      desc: <p>The identity of address.</p>
    - pickup_time_id (string) REQUIRED
      desc: <p>The pickup time id.&nbsp;Retrieved from v2.logistics.get_mass_shipping_parameter, you can only select one from the time_slot_list.</p><p><br /></p>
- dropoff (object) REQUIRED
  desc: Required parameter ONLY if GetParameterForInit returns "dropoff" or if GetLogisticsInfo returns "dropoff" under "info_needed" for the same order. Deve
    - branch_id (int64) REQUIRED
      sample: 0
      desc: <p>The identity of branch.</p>
    - sender_real_name (string) REQUIRED
      desc: The real name of sender.
    - tracking_number (string) REQUIRED
      desc: <p>Need input this field when "tracking_number" is returned from "info_need". Please note that this tracking number is assigned by third-party shippin
- non_integrated (object) REQUIRED
  desc: <p>Optional parameter when get_mass_shipping_parameter returns "non-integrated" under "info_needed".</p>
    - tracking_number (object[]) REQUIRED
      desc: <p>Optional parameter for non-integrated channel order. The tracking number assigned by the shipping carrier for item shipment.</p>
        - package_number (string) REQUIRED
          desc: <p>Shopee's unique identifier for the package under an order.</p>
        - tracking_number (string) REQUIRED
          desc: <p>Optional parameter for non-integrated channel order. The tracking number assigned by the shipping carrier for item shipment.</p>

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
success_list (object[]): <p>Success package list.</p>
  package_number (string): <p>Shopee's unique identifier for the package under an order.</p>
fail_list (object[]): <p>Fail package list.</p>
  package_number (string): <p>Shopee's unique identifier for the package under an order.</p>
  fail_reason (string): <p>Reason for failure.</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "e3e3e7f32deed04cc72ddcb0da0c5301:010002a07d0bfcf4:0000007fae5e5a35",
    "response": {
        "fail_list": [
            {
                "fail_reason": "Package is not under the specified fulfilment channel",
                "package_number": "OFG192433773204150"
            }
        ],
        "success_list": [
            {
                "package_number": "OFG192433821205164"
            }
        ]
    }
}
```
