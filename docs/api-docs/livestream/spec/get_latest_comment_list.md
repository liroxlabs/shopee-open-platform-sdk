# v2.livestream.get_latest_comment_list

method: GET  path: /api/v2/livestream/get_latest_comment_list

## Request Parameters

- session_id (int64) REQUIRED
  sample: 6236215
  desc: <p>The identifier of livestream session.</p>
- offset (int32) REQUIRED
  sample: 0
  desc: <p>Specifies the starting entry of data to return in the current call. Default is 0, if data is more than one page, the offset can be some entry to st

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  next_offset (int32): <p>The offset for next page request.</p>
  list (object[]): 
    comment_id (int64): <p>The identifier of comment.</p>
    content (string): <p>The content of comment.</p>
    timestamp (timestamp): <p>Timestamp for posting comment.&nbsp;It's unix timestamp in seconds.</p>
    user_id (int64): <p>The user id of the one who posted the comment.</p>
    username (string): <p>The username of the one who posted comment.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "ae9e59cf358b59d7f940552176cb9d01",
	"response": {
		"next_offset": 321231,
		"list": [
			{
				"comment_id": 273887178,
				"content": "hello",
				"timestamp": 1747744785,
				"user_id": 123,
				"username": "user1"
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/livestream/get_latest_comment_list?access_token=access_token&offset=0&partner_id=partner_id&session_id=6236215&sign=sign&timestamp=timestamp&user_id=user_id")
.asString();
```
