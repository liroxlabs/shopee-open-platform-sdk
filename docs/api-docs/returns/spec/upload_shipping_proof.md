# v2.returns.upload_shipping_proof

method: POST  path: /api/v2/returns/upload_shipping_proof

## Request Parameters

- return_sn (string) REQUIRED
  desc: <p>The serial number of return.</p>
- reverse_logistics_carrier_id (int64) REQUIRED
  desc: <p>Unique ID of non-integrated reverse logistics channel used by seller.</p>
- reverse_logistics_carrier_name (string) REQUIRED
  desc: <p>Non-integrated reverse logistics channel name used by seller.</p>
- tracking_number (string) REQUIRED
  desc: <p>Tracking number used in seller arrange. Required when&nbsp;is_tracking_number_required = true in v2.returns.get_shipping_carrier.</p>
- image_id_list (object[]) REQUIRED
  desc: <p>List of image_id of shipping proof image. Required when&nbsp;is_shipping_image_file_mandatory = true in v2.returns.get_shipping_carrier. Max: 3.</p
    - image_id (string) REQUIRED
      desc: <p>Unique image_id.</p>
- remarks (string) REQUIRED
  desc: <p>Optional remarks</p>

## Response Parameters

error (string): <p>Indicate error code if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. If success, return success</p>
request_id (string): <p>The identifier for an API request for error tracking</p>
response (object): <p>Detail informations you are querying. For this API will return null.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "200203171852695",
	"response": {}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/returns/upload_shipping_proof?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"image_id_list\": [
      {
         \"image_id\": \"-\"
      }
   ],
   \"remarks\": \"-\",
   \"return_sn\": \"-\",
   \"reverse_logistics_carrier_id\": 0,
   \"reverse_logistics_carrier_name\": \"-\",
   \"tracking_number\": \"-\"
}")
.asString();
```
