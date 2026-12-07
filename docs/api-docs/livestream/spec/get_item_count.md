# v2.livestream.get_item_count

method: GET  path: /api/v2/livestream/get_item_count

## Request Parameters

- session_id (int64) REQUIRED
  sample: 6236215
  desc: <p>The identifier of livestream session.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  item_count (int64): <p>The number of items in the shopping bag of this session.</p>
  max_item_count (int64): <p>The maximum number of items allowed in the shopping bag of this session.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "fd94a60a358bad15e2af65d7c26f1b01",
	"response": {
		"item_count": 10,
		"max_item_count": 100
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/livestream/get_item_count?access_token=access_token&partner_id=partner_id&session_id=6236215&sign=sign&timestamp=timestamp&user_id=user_id")
.asString();
```
