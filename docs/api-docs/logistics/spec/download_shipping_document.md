# v2.logistics.download_shipping_document

method: POST  path: /api/v2/logistics/download_shipping_document

## Request Parameters

- shipping_document_type (string) REQUIRED
  sample: NORMAL_AIR_WAYBILL
  desc: <p>The type of shipping document. Available values: NORMAL_AIR_WAYBILL, THERMAL_AIR_WAYBILL, NORMAL_JOB_AIR_WAYBILL, THERMAL_JOB_AIR_WAYBILL, THERMAL_
- order_list (object[]) REQUIRED
  desc: <p>The list of orders you need to download it's shipping document. Limit [1, 50]. Orders must be from the same courier</p>
    - order_sn (string) REQUIRED
      sample: 201118BCKPJQQ8
      desc: Shopee's unique identifier for an order.
    - package_number (string) REQUIRED
      sample: 2485710696837122445
      desc: Shopee's unique identifier for the package under an order. You should't fill the field with empty string when there is't a package number.

## Response Parameters

waybill (file): <p>The waybill file.</p>

## Response Sample

```json
If Success, this api will return a waybill file.
If Fail, this api will return the error message as the example below.
{
    "error":"logistics.xxxxx",
    "message":"The package can not print now, please .......",
    "request_id":"814468c0f07157681b78f6f0b58030db"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://open.admin.shopee.io/api/v2/logistics/download_shipping_document?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"order_list\": [
      {
         \"order_sn\": \"201118BCKPJQQ8\",
         \"package_number\": \"2485710696837122445\"
      }
   ],
   \"shipping_document_type\": \"NORMAL_AIR_WAYBILL\"
}")
.asString();
```
