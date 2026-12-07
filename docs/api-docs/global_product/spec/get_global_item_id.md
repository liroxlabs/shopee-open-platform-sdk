# v2.global_product.get_global_item_id

method: GET  path: /api/v2/global_product/get_global_item_id

## Request Parameters

- shop_id (int) REQUIRED
  sample: 1889756
  desc: Id of shop.
- item_id_list (int[]) REQUIRED
  sample: [1003698]
  desc: Item id list. Length limit is [1,20].

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  item_id_map (object[]): 
    item_id (int): Id of item.
    global_item_id (int): Id of global item.

## Response Sample

```json
{
"error": "",
"message": "",
"warning": "",
"request_id": "aaaaaaa",
"response": {
"item_id_map": [{
"item_id": 123,
"global_item_id": 456
}]
}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/global_product/get_global_item_id?access_token=access_token&item_id_list=13233406680,17924576533&merchant_id=merchant_id&partner_id=partner_id&shop_id=1889756&sign=sign&timestamp=timestamp")
.asString();
```
