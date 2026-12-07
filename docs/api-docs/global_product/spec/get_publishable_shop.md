# v2.global_product.get_publishable_shop

method: GET  path: /api/v2/global_product/get_publishable_shop

## Request Parameters

- global_item_id (int) REQUIRED
  sample: 3000141126
  desc: Id of global item.
- shop_id_list (int[]) REQUIRED
  sample: [3000141126, 3000141127]
  desc: <p>Shop id list for checking if the shop is publishable.If not input the list, will return the first 300 publishable shop list in response<br /></p>

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  publishable_shop (object[]): Detail of publishable shops.
    shop_id (int): Id of publishable shop.
    shop_region (string): Region of published shop.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "369c79e9a42147f6912e2bf21c96ba23",
    "response": {
        "publishable_shop": [
            {
                "shop_id": 1000567,
                "shop_region": "TW"
            }
        ]
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/global_product/get_publishable_shop?global_item_id=3000141126&merchant_id=merchant_id&partner_id=partner_id&access_token=access_token&timestamp=timestamp&sign=sign")
.asString();
```
