# v2.first_mile.generate_and_bind_first_mile_tracking_number

method: POST  path: /api/v2/first_mile/generate_and_bind_first_mile_tracking_number

## Request Parameters

- shipment_method (string) REQUIRED
  sample: courier_delivery
  desc: <p>The shipment method for generate and bind orders. Available value:&nbsp;courier_delivery.</p>
- region (string) REQUIRED
  sample: CN
  desc: <p>Use this field to specify the region you want to ship parcel. Available value:&nbsp;CN.</p>
- order_list (object[]) REQUIRED
  desc: <p>The list of order_sn. You can specify up to 50 order_sns in this call. One fm_tn maximum number of total bind orders is 10000.</p>
    - order_sn (string) REQUIRED
      sample: 2410106R7TSAJR
      desc: <p>Shopee's unique identifier for an order.</p>
    - package_number (string) REQUIRED
      desc: <p>Shopee's unique identifier for the package under an order. You should fill the field with empty string when there isn't a package number.<br /></p>
- courier_delivery_info (object) REQUIRED
  desc: <p>The set of information you need to generate FM tracking number and bind orders.</p>
    - address_id (int64) REQUIRED
      sample: 11222
      desc: <p>The identity of address. Retrieved from v2.logistics.get_address_list, address_type need to be FIRST_MILE_PICKUP_ADDRESS.</p>
    - warehouse_id (string) REQUIRED
      sample: ECP04
      desc: <p>The identity of transit warehouse address. Retrieved from&nbsp;v2.first_mile.get_transit_warehouse_list.<br /></p>
    - logistics_product_id (int64) REQUIRED
      sample: 1010004
      desc: <p>The definition of logistics product ID:&nbsp;</p><p>1010003 (kuaidi100 to C) - seller book courier pickup and pay offline</p><p>1010004 (kuaidi100 
    - prepaid_account_id (int64) REQUIRED
      sample: 21
      desc: <p>ID of prepaid account. Retrieved from&nbsp;v2.merchant.get_merchant_prepaid_account_list.</p>
    - courier_service_id (string) REQUIRED
      sample: LCN70002
      desc: <p>The identity of courier service. Retrieved from v2.first_mile.get_courier_delivery_channel_list.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  binding_id (string): <p>Binding ID</p>
  success_list (object[]): 
    order_sn (string): <p>Shopee's unique identifier for an order.</p>
    package_number (string): <p>Shopee's unique identifier for the package under an order.<br /></p>
  fail_list (object[]): 
    order_sn (string): <p>Shopee's unique identifier for an order.</p>
    package_number (string): <p>Shopee's unique identifier for the package under an order.</p>
    fail_error (string): <p>Indicate error type if one element hit error.</p>
    fail_message (string): <p>Indicate error details if one element hit error.</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "317a860d24a78058b47d1a5ae67ff700:040000d06621af77:0300021f9befdc9c",
    "response": {
        "binding_id": "DCN241681623620GU",
        "success_list": [
            {
                "order_sn": "2410106R7TSAJR",
                "package_number": null
            }
        ]
        "fail_list": [
            {
                "order_sn": "2004239MRBBFPJ",
                "package_number": "",
                "fail_error": "firstmile.package_has_bind",
                "fail_message": "Package (order_sn: 2004239MRBBFPJ, package_number: ) has been bind to first mile code."
            }
        ]
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/first_mile/generate_and_bind_first_mile_tracking_number?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"courier_delivery_info\": {
      \"address_id\": 11222,
      \"courier_service_id\": \"LCN70002\",
      \"logistics_product_id\": 1010004,
      \"prepaid_account_id\": 21,
      \"warehouse_id\": \"ECP04\"
   },
   \"order_list\": [
      {
         \"order_sn\": \"2410106R7TSAJR\"
      },
      {
         \"order_sn\": \"2004239MRBBFPJ\"
      }
   ],
   \"region\": \"CN\",
   \"shipment_method\": \"courier_delivery\"
}")
.asString();
```
