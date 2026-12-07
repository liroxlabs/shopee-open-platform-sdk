# v2.logistics.download_booking_shipping_document

method: POST  path: /api/v2/logistics/download_booking_shipping_document

## Request Parameters

- shipping_document_type (string) REQUIRED
  sample: NORMAL_AIR_WAYBILL
  desc: <p>The type of shipping document. Available values: NORMAL_AIR_WAYBILL,THERMAL_AIR_WAYBILL<br /></p>
- booking_list (object[]) REQUIRED
  desc: <p>The list of bookings you want to get. limit [1,50]<br /></p>
    - booking_sn (string) REQUIRED
      sample: 201201E81SYYKE
      desc: <p>Shopee's unique identifier for a booking.<br /></p>

## Response Parameters

waybill (file): <p>The waybill file.<br /></p>

## Response Sample

```json
{
	"waybill": "path/to/file"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://open.admin.uat.shopee.io/api/v2/logistics/download_booking_shipping_document?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"booking_list\": [
      {
         \"booking_sn\": \"201201E81SYYKE\"
      }
   ],
   \"shipping_document_type\": \"NORMAL_AIR_WAYBILL\"
}")
.asString();
```
