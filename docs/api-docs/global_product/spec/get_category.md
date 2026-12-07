# v2.global_product.get_category

method: GET  path: /api/v2/global_product/get_category

## Request Parameters

- language (string) REQUIRED
  sample: zh-hans
  desc: <p>Display language. Language should be one of "zh-hans", "en"</p>

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  category_list (object[]): 
    category_id (int): <p>ID for category.<br /></p>
    parent_category_id (int): <p>ID for parent category.<br /></p>
    original_category_name (string): <p>English category name.<br /></p>
    display_category_name (string): <p>Display category name, it depends on what language you have uploaded<br /></p>
    has_children (boolean): <p>Whether this category has active children category.<br /></p>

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
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/global_product/get_category?sign=sign&merchant_id=merchant_id&partner_id=partner_id&language=zh-hans&access_token=access_token&timestamp=timestamp")
.asString();
```
