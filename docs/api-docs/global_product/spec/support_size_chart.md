# v2.global_product.support_size_chart

method: GET  path: /api/v2/global_product/support_size_chart

## Request Parameters

- category_id (int) REQUIRED
  sample: 11364
  desc: Id of category.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning massage.
request_id (string): The identifier of the API request for error tracking.
response (object): 
  support_size_chart (boolean): If category support size chart.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "fb2a1488b90c4a26a2dcd62da761ad48",
    "response": {
        "support_size_chart": true
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/global_product/support_size_chart?category_id=11364&access_token=access_token&timestamp=timestamp&sign=sign&merchant_id=merchant_id&partner_id=partner_id")
.asString();
```
