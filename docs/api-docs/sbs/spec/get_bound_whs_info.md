# v2.sbs.get_bound_whs_info

method: GET  path: /api/v2/sbs/get_bound_whs_info

## Request Parameters


## Response Parameters

message (string): 
response (object): 
  list (object[]): 
    shop_id (int64): 
    bound_whs (object[]): 
      whs_region (string): <p>the warehouse region bound with the shop</p>
      whs_ids (string): <p>the warehouse id bound with the shop</p>
error (string): 

## Response Sample

```json
{
	"message": "",
	"response": {
		"list": [
			{
				"shop_id": 123,
				"bound_whs": [
					{
						"whs_region": "SG",
						"whs_ids": "SGL,SGC"
					}
				]
			}
		]
	},
	"error": ""
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.uat.shopeemobile.com/api/v2/fbs/shop/get_bound_whs_info?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
