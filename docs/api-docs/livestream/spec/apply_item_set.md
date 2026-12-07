# v2.livestream.apply_item_set

method: POST  path: /api/v2/livestream/apply_item_set

## Request Parameters

- session_id (int64) REQUIRED
  sample: 6236215
  desc: <p>The identifier of livestream session.</p>
- item_set_ids (int64[]) REQUIRED
  sample: [1,2,3]
  desc: <p>List of item set id to apply.</p>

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
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/livestream/apply_item_set?access_token=access_token&partner_id=partner_id&sign=sign&timestamp=timestamp&user_id=user_id")
.header("Content-Type","application/json")
.body("{
   \"item_set_ids\": [
      1,
      2,
      3
   ],
   \"session_id\": 6236215
}")
.asString();
```
