# v2.first_mile.get_courier_delivery_waybill

method: POST  path: /api/v2/first_mile/get_courier_delivery_waybill

## Request Parameters

- binding_id_list (string[]) REQUIRED
  sample: ["DCN248699144540RU"]
  desc: <p>Binding ID list of waybill. System limits maximum of Binding ID to 50.&nbsp;&nbsp;</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  waybill_list (object[]): 
    binding_id (string): <p>Binding ID</p>
    shipping_label_url (string): <p>URL for downloading waybill.</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "317a860d2521fa85e76cd76ba52bec00:040000c64b5983c6:0300026bdab1778e",
    "response": {
        "waybill_list": [
            {
                "binding_id": "DCN248699144540RU",
                "shipping_label_url": "http://api.kuaidi100.com/label/getImage/20240620/AE6449DBB3FF4E7F80A36EA1A0DF17E2"
            }
        ]
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/first_mile/get_courier_delivery_waybill?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"binding_id_list\": [
      \"DCN248699144540RU\"
   ]
}")
.asString();
```
