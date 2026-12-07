# v2.ads.edit_gms_item_product_campaign

method: POST  path: /api/v2/ads/edit_gms_item_product_campaign

## Request Parameters

- campaign_id (int64) REQUIRED
  sample: 325325235
  desc: <p>The GMS Campaign ID. Provide if available.<br /></p>
- edit_action (string) REQUIRED
  sample: add
  desc: <p>The following is the list of possible actions:</p><p>&nbsp;&nbsp;&nbsp;&nbsp;add</p><p>&nbsp;&nbsp;&nbsp;&nbsp;remove</p>
- item_id_list (int64[]) REQUIRED
  sample: [124312,123412,124124]
  desc: <p>Item IDs to add / remove. Minimum 1 Item ID. Maximum 30 Item IDs.<br /></p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Indicate warning details if hit warning. Empty if no warning happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  campaign_id (int64): <p>GMS Campaign ID<br /></p>

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"warning": "-",
	"request_id": "-",
	"response": {
		"campaign_id": 0
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/ads/edit_gms_item_product_campaign?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"campaign_id\": 325325235,
   \"edit_action\": \"add\",
   \"item_id_list\": [
      124312,
      123412,
      124124
   ]
}")
.asString();
```
