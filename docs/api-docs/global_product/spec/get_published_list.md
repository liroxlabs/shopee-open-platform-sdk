# v2.global_product.get_published_list

method: GET  path: /api/v2/global_product/get_published_list

## Request Parameters

- global_item_id (int) REQUIRED
  sample: 3000141126
  desc: Id of global item.
- shop_id_list (int[]) REQUIRED
  sample: [220750716,220056389]
  desc: <p>Shop id list for checking if the shop is publishable.If not input the list, will return the first 300 publishable shop list in response after the&n

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  published_item (object[]): Detail of published items.
    shop_id (int): Shop id corresponding to the published item.
    shop_region (string): Region of shop.
    item_id (int): Id of published item.
    item_status (int): <p>Status of published item.Applicable values: 0.DELETED(Item is deleted by seller himself),1.NORMAL, 2.BANNED,3.REVIEWI

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "369c79e9a42147f6912e2bf21c96ba23",
    "response": {
        "published_item": [
            {
                "shop_id": 1000567,
                "shop_region": "TW",
                "item_id": 1899023,
                "item_status": 1
            }
        ]
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/global_product/get_published_list?access_token=access_token&global_item_id=3000141126&merchant_id=merchant_id&partner_id=partner_id&sign=sign&timestamp=timestamp")
.asString();
```
