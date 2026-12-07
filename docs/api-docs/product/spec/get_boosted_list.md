# v2.product.get_boosted_list

method: GET  path: /api/v2/product/get_boosted_list

## Request Parameters


## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  item_list (object[]): 
    item_id (int): Shopee's unique identifier for an item
    cool_down_second (int): Remain cool down time

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "053ee90ef2bf472598b98208af02c8ad",
    "response": {
        "item_list": [
            {
                "item_id": 3200139749,
                "cool_down_second": 59
            },
            {
                "item_id": 3400138725,
                "cool_down_second": 59
            },
            {
                "item_id": 2400143710,
                "cool_down_second": 59
            },
            {
                "item_id": 2300069665,
                "cool_down_second": 59
            },
            {
                "item_id": 2700128119,
                "cool_down_second": 59
            }
        ]
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/get_boosted_list?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
