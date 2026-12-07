# v2.livestream.get_session_metric

method: GET  path: /api/v2/livestream/get_session_metric

## Request Parameters

- session_id (int64) REQUIRED
  sample: 6236215
  desc: <p>The identifier of livestream session.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  gmv (float): <p>Value of placed orders (paid and unpaid) during Livestream, including sales from cancelled orders.<br /></p>
  atc (int64): <p>Number of "Add To Cart" button clicked for all products in the orange bag during livestream.<br /></p>
  ctr (float): <p>Number of products clicks divided by Number of Livestream views.<br /></p>
  co (float): <p>Amount of product orders from the stream divided by Amount of product clicks from the stream.<br /></p>
  orders (int64): <p>Number of placed orders (paid and unpaid) during Livestream, including cancelled orders.<br /></p>
  ccu (int64): <p>Number of viewers during stream.</p>
  engage_ccu_1m (int64): <p>Number of Concurrent viewers in the stream that have watched for more than 1 minute.<br /></p>
  peak_ccu (int64): <p>Highest number of viewers during stream.<br /></p>
  likes (int64): <p>Number of "Like" clicked during livestream.<br /></p>
  comments (int64): <p>Number of comments acquired during the stream.<br /></p>
  shares (int64): <p>Number of shares created during the stream.<br /></p>
  views (int64): <p>Number of views from the stream.<br /></p>
  avg_viewing_duration (int64): <p>Average of Viewer duration watching in the stream.<br /></p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "e3e3e7f3360690a5b55f0689f8a4e801",
	"response": {
		"gmv": 1,
		"atc": 1,
		"ctr": 0.1,
		"co": 0.1,
		"orders": 1,
		"ccu": 1,
		"engage_ccu_1m": 1,
		"peak_ccu": 1,
		"likes": 1,
		"comments": 1,
		"shares": 1,
		"views": 1,
		"avg_viewing_duration": 1
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/livestream/get_session_metric?access_token=access_token&partner_id=partner_id&session_id=6236215&sign=sign&timestamp=timestamp&user_id=user_id")
.asString();
```
