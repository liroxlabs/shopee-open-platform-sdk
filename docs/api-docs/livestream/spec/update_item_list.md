# v2.livestream.update_item_list

method: POST  path: /api/v2/livestream/update_item_list

## Request Parameters

- session_id (int64) REQUIRED
  sample: 6236215
  desc: <p>The identifier of livestream session.</p>
- item_list (object[]) REQUIRED
  desc: <p>The list of item with updated order.</p>
    - item_id (int64) REQUIRED
      sample: 123
      desc: <p>Shopee's unique identifier for an item.</p>
    - shop_id (int64) REQUIRED
      sample: 3
      desc: <p>The shop id of this item.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "ae9e59cf358b59d7f940552176cb9d01",
	"response": {}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/livestream/update_item_list?access_token=access_token&partner_id=partner_id&sign=sign&timestamp=timestamp&user_id=user_id")
.header("Content-Type","application/json")
.body("{
   \"item_list\": [
      {
         \"item_id\": 123,
         \"shop_id\": 3
      }
   ],
   \"session_id\": 6236215
}")
.asString();
```
