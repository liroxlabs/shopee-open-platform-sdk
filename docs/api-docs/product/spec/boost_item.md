# v2.product.boost_item

method: POST  path: /api/v2/product/boost_item

## Request Parameters

- item_id_list (int64[]) REQUIRED
  desc: Shopee's unique identifier for an item, limit:[1,5]

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  failure_list (object[]): 
    item_id (int64): Failed item ID.
    failed_reason (string): Reason for failure.
  success_list (object): 
    item_id_list (int64[]): Success item ID.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "f87047722d944258827fd0c5ee5a3e4b",
    "response": {
        "failure_list": [
            {
                "item_id": 2300069665,
                "failed_reason": "can not boost item repeatedly"
            },
            {
                "item_id": 2400143710,
                "failed_reason": "can not boost item repeatedly"
            },
            {
                "item_id": 2700128119,
                "failed_reason": "can not boost item repeatedly"
            },
            {
                "item_id": 3200139749,
                "failed_reason": "can not boost item repeatedly"
            }
        ],
        "success_list": {
            "item_id_list": [
                3400138725
            ]
        }
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/product/boost_item?timestamp=timestamp&shop_id=shop_id&partner_id=partner_id&sign=sign&access_token=access_token")
.header("Content-Type","application/json")
.body("{
   \"item_id_list\": [
      2300069665,
      2400143710,
      2700128119,
      3200139749,
      3400138725
   ]
}")
.asString();
```
