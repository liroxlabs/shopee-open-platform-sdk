# v2.first_mile.bind_first_mile_tracking_number

method: POST  path: /api/v2/first_mile/bind_first_mile_tracking_number

## Request Parameters

- first_mile_tracking_number (string) REQUIRED
  sample: CNF731738838434210105
  desc: <p>If using "pickup" or "self_deliver" as the shipment method the "first_mile_tracking_number" field should pass the value generated from v2.first_mil
- shipment_method (string) REQUIRED
  sample: pickup
  desc: <p>The shipment method for bound orders, should be pickup, dropoff or self_deliver.</p>
- region (string) REQUIRED
  sample: cn
  desc: <p>Use this field to specify the region you want to ship parcel.</p><p>Available value: cn,kr.&nbsp;</p><p>Please fill in the field according to the r
- logistics_channel_id (int32) REQUIRED
  sample: 813
  desc: <p>The identity of first-mile logistic channel.</p><p>If you using "dropoff" or "pickup" as shipment method, please call&nbsp;v2.first_mile.get_channe
- volume (float) REQUIRED
  sample: 1.0
  desc: The volume of the parcel.
- weight (float) REQUIRED
  sample: 2.0
  desc: The weight of the parcel.
- width (float) REQUIRED
  sample: 3.0
  desc: The width of the parcel.
- length (float) REQUIRED
  sample: 4.0
  desc: The length of the parcel.
- height (float) REQUIRED
  sample: 5.0
  desc: The height of the parcel.
- order_list (object[]) REQUIRED
  desc: The set of ordersn. You can specify up to 50 ordersns in this call.one fm_tn maximum number of total bind orders is 10000.
    - order_sn (string) REQUIRED
      sample: 201229TVRKVB8W
      desc: Shopee's unique identifier for an order.
    - package_number (string) REQUIRED
      desc: Shopee's unique identifier for the package under an order. You should't fill the field with empty string when there is't a package number.
- warehouse_id (string) REQUIRED
  sample: ECP03
  desc: <p>The identity of transit warehouse address. Retrieved from&nbsp;v2.first_mile.get_transit_warehouse_list.</p><p><br /></p><p>Note: <b>When the first
- warehouse_type (int32) REQUIRED
  sample: 0
  desc: <p>Warehouse type.&nbsp;Retrieved from&nbsp;v2.first_mile.get_transit_warehouse_list.<br />0 = normal warehouse<br />1 = vendor warehouse</p><p><br />

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (object[]): Indicate warning message you should take care.
  order_sn (string): Shopee's unique identifier for an order.
response (object): Detail informations you are querying.
  first_mile_tracking_number (string): The first mile tracking number
  order_list (object[]): The list of orders.
    order_sn (string): Shopee's unique identifier for an order.
    package_number (string): Shopee's unique identifier for the package under an order.
    fail_error (string): Indicate error type if one element hit error.
    fail_message (string): Indicate error details if one element hit error.

## Response Sample

```json
{
    "error":"",
    "message":"",
    "response":{
        "first_mile_tracking_number":"CNF081531393648221122",
        "order_list":[
            {
                "order_sn":"221120K01C37DU"
            },
            {
                "order_sn":"221120H7XD3PMA"
            },
            {
                "order_sn":"221120J5UN7JMX"
            },
            {
                "order_sn":"221120JG2K19J2"
            },
            {
                "order_sn":"221120JT3XGS1J"
            },
            {
                "order_sn":"221119GAB7FW8H"
            },
            {
                "order_sn":"221120HRKXVTEB"
            },
            {
                "order_sn":"221121K68M6GV2"
            },
            {
                "order_sn":"221119GF37711Y"
            },
            {
                "order_sn":"221120J9QAVWFH"
            },
            {
                "order_sn":"221120JPUNFCXP"
            },
            {
                "order_sn":"221120JXSE2F4X"
            },
            {
                "order_sn":"221120GWUAE4GF"
            },
            {
                "order_sn":"221120JHJ7WC58"
            }
        ]
    },
    "request_id":"1267bbc898d7703d143a065472245920"
}
```
