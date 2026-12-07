# v2.product.get_direct_item_list

method: GET  path: /api/v2/product/get_direct_item_list

## Request Parameters

- main_item_id (int64[]) REQUIRED
  sample: 801931707
  desc: <p>Item id of main shop.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Warning message.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  list (object[]): 
    main_item_id (int64): <p>Item id of main shop.</p>
    direct_item_list (object[]): 
      direct_shop_id (int64): <p>Id of direct shop.</p>
      direct_item_id (int64): <p>Item id of direct shop.</p>

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"warning": "-",
	"request_id": "-",
	"response": {
		"list": [
			{
				"main_item_id": 801931707,
				"direct_item_list": [
					{
						"direct_shop_id": 224499453,
						"direct_item_id": 843997552
					}
				]
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/get_direct_item_list?access_token=access_token&main_item_id=%5B801931707%5D&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
