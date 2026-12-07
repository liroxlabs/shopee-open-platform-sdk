# v2.ads.list_gms_user_deleted_item

method: POST  path: /api/v2/ads/list_gms_user_deleted_item

## Request Parameters

- offset (int32) REQUIRED
  sample: 100
  desc: <p>Specifies the starting point, or the number of records to skip. Default is 0.</p>
- limit (int32) REQUIRED
  sample: 100
  desc: <p>Specifies the maximum number of records to show. Default is 50. Maximum is 100.<br /></p>

## Response Parameters

error (string): 
message (string): 
warning (string): 
request_id (string): 
response (object): 
  campaign_id (int64): <p>GMS Campaign ID</p>
  item_id_list (int64[]): <p>List of Item IDs</p>
  total (int64): <p>Total number of Item IDs</p>
  has_next_page (boolean): <p>Indicate that there are more item IDs.</p>

## Response Sample

```json
{
	"error": "Indicate error type if hit error. Empty if no error happened.",
	"message": "Indicate error details if hit error. Empty if no error happened.",
	"warning": "Indicate warning details if hit warning. Empty if no warning happened.",
	"request_id": "The identifier for an API request for error tracking.",
	"response": {
		"campaign_id": 12412412,
		"item_id_list": [
			112321324,
			122323241,
			2232142
		],
		"total": 200
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/ads/list_gms_user_deleted_item?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"limit\": 100,
   \"offset\": 100
}")
.asString();
```
