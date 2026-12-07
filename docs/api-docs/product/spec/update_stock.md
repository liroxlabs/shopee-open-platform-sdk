# v2.product.update_stock

method: POST  path: /api/v2/product/update_stock

## Request Parameters

- item_id (int64) REQUIRED
  sample: 1000
  desc: ID of item.
- stock_list (object[]) REQUIRED
  desc: Length should be between 1 to 50.
    - model_id (int64) REQUIRED
      desc: 0 for no model item.
    - seller_stock (object[]) REQUIRED
      desc: <p>new stock info（Please notice that stock(including Seller Stock and Shopee Stock) should be larger than or equal to real-time reserved stock）<br /><
        - location_id (string) REQUIRED
          desc: <p>location id, you can get the location id from v2.shop.get_warehouse_detail api, if seller don't have any warehouse, you don't need to upload this f
        - stock (int64) REQUIRED
          desc: <p>stock</p>

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  failure_list (object[]): Fail model list.
    model_id (int64): ID of model.
    failed_reason (string): Reason for failure.
  success_list (object[]): Success model list.
    model_id (int64): ID of model.
    location_id (string): <p>location id; This field and the stock field are returned in pairs<br /></p>
    stock (int64): <p>stock;This field is returned if seller stock is used in the request, and normal stock fields are not returned.<br /><

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"warning": "-",
	"request_id": "-",
	"response": {
		"failure_list": [
			{
				"model_id": 0,
				"failed_reason": "-"
			}
		],
		"success_list": [
			{
				"model_id": 0,
				"location_id": "-",
				"stock": 0
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/product/update_stock?sign=sign&access_token=access_token&timestamp=timestamp&shop_id=shop_id&partner_id=partner_id")
.header("Content-Type","application/json")
.body("{
   \"item_id\": 1000,
   \"stock_list\": [
      {
         \"model_id\": 0,

         \"seller_stock\": [
            {
               \"location_id\": \"-\",
               \"stock\": 0
            }
         ]
      }
   ]
}")
.asString();
```
