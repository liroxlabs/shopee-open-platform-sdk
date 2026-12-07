# v2.product.get_category

method: GET  path: /api/v2/product/get_category

## Request Parameters

- language (string) REQUIRED
  sample: zh-hans
  desc: <p>If language is not uploaded, the default language=en, the following are the languages supported by different markets SG: en ; MY: en / ms-my / zh-h

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  category_list (object[]): 
    category_id (int64): ID for category.
    parent_category_id (int64): ID for parent category.
    original_category_name (string): Default name for category.
    display_category_name (string): Display name dependent on display name.
    has_children (boolean): Whether this category has active children category.

## Response Sample

```json
{
"error": "",
"message": "",
"warning": "",
"request_id": "aaaaaaa",
"response": {
"category_list": [{
"category_id": 123,
"parent_category_id": 456,
"original_category_name": "aaa",
"display_category_name": "bbb",
"has_children": false
}]
}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/get_category?language=zh-hans&access_token=access_token&timestamp=timestamp&sign=sign&shop_id=shop_id&partner_id=partner_id")
.asString();
```
