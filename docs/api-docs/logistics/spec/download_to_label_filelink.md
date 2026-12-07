# v2.logistics.download_to_label_filelink

method: POST  path: /api/v2/logistics/download_to_label_filelink

## Request Parameters

- sorting_group (int32) REQUIRED
  sample: 1
  desc: <p>Sorting Group of the TO. Available value:</p><p>1:North</p><p>2:South</p>
- quantity (int32) REQUIRED
  sample: 1
  desc: <p>Specifies the TO quantity, up to a maximum of 100 per request. If not specified, the default value is 1</p>

## Response Parameters

file_link (string): <p>The download link to the waybill file. The link will be valid for 30 minutes.</p>

## Response Sample

```json
{
	"file_link": "https://sfile-origin.sp-cdn.susercontent.com/sd/test.pdf"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/download_to_label_filelink?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"quantity\": 1,
   \"sorting_group\": 1
}")
.asString();
```
