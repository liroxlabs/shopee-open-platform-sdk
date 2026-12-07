# v2.livestream.get_session_detail

method: GET  path: /api/v2/livestream/get_session_detail

## Request Parameters

- session_id (int64) REQUIRED
  sample: 6236215
  desc: <p>The identifier of livestream session.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): <p>Detail informations you are querying.</p>
  session_id (int64): <p>The identifier of livestream session.</p>
  title (string): <p>The title of the livestream session.</p>
  description (string): <p>The description of the livestream session.</p>
  cover_image_url (string): <p>The cover image URL of the livestream session.</p>
  status (int32): <p>The status of the livestream session, the enumeration values are as follows:</p><p>0 - Initial</p><p>1 - Ongoing</p><
  share_url (string): <p>The share link of the livestream session.</p>
  is_test (boolean): <p>Indicate whether this livestream session if for testing purpose only.</p>
  create_time (int64): <p>The creation time of the livestream session. It's unix timestamp in seconds.</p>
  update_time (int64): <p>The update time of the livestream session. It's unix timestamp in seconds.</p>
  start_time (int64): <p>The start time of the livestream session, 0 if session is not started yet.&nbsp;It's unix timestamp in seconds.</p>
  end_time (int64): <p>The end time of livestream session, 0 if session is not ended yet.&nbsp;It's unix timestamp in seconds.</p>
  stream_url_list (object): 
    push_url (string): <p>The push stream url for the livestream session.</p>
    push_key (string): <p>The push stream key for the livestream session.</p>
    play_url (string): <p>The pull stream url of the livestream session.</p>
    domain_id (int64): <p>The identifier of the stream domain, need to be passed in request for v2.livestream.start_session.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "e3e3e7f3360690a5b55f0689f8a4e801",
	"response": {
		"session_id": 6236215,
		"title": "test title",
		"description": "test description",
		"cover_image_url": "https://cf.shopee.sg/file/id-11134104-7r98o-m9y7ly25ngg927",
		"status": 1,
		"share_url": "https://live.test.shopee.co.id/share?from=live&session=6905656",
		"is_test": false,
		"create_time": 1747651742003,
		"update_time": 1747651742003,
		"start_time": 1747651742003,
		"end_time": 1747651742003,
		"stream_url_list": {
			"push_url": "rtmp://push-zl.lvb.test.shopee.co.id/live",
			"push_key": "id-test-1987885338002432-6905656?zlSecret=61ef843a6d8e48357ac3d94db52447bf&zlTime=682FF4B1&pushDomain=push-zl.lvb.test.shopee.co.id&cdnID=ZENLAYER&session_id=6905656",
			"play_url": "http://play-zl.livestream.test.shopee.co.id/live/id-test-1987885338002432-6905656.flv?auditkey=1.0~9EzaSlc1o3iNfkh_yixD-7yKuXaLPvJNR3CXbUw_8mN08xmA2QEcpACaVOBSP61kDO4cbhwVwM5B10kAms4mgKsTQJS-ji50MBDkH-m81cE~e298bae2599bf1447f21131e2d73a6baf97bd9edcbe460a17e09cdce2c80c40d&cdnID=ZENLAYER&expire_ts=1747714157",
			"domain_id": 57
		}
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/livestream/get_session_detail?access_token=access_token&partner_id=partner_id&session_id=6236215&sign=sign&timestamp=timestamp&user_id=user_id")
.asString();
```
