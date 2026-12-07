# v2.global_product.category_recommend

method: GET  path: /api/v2/global_product/category_recommend

## Request Parameters

- global_item_name (string) REQUIRED
  sample: Head
  desc: name of item
- global_product_cover_image (string) REQUIRED
  sample: 16bdad2c365f1fccea7664e69b696571
  desc: <p>Please use the image id returned by v2.media_space.upload_image api, we will ignore if this field is empty string<br /></p>

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Indicate waring details if hit waring. Empty if no waring happened.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  category_id (int[]): Shopee's unique identifier for a category.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "b2e4e0cdab4748f89301ca41e0587e73",
    "response": {
        "category_id": [1000734,1000382,100093]
    }
}

```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/global_product/category_recommend?access_token=access_token&global_item_name=Head&merchant_id=merchant_id&partner_id=partner_id&sign=sign&timestamp=timestamp")
.asString();
```
