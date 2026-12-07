# v2.video.get_video_detail_metric_trend

method: GET  path: /api/v2/video/get_video_detail_metric_trend

## Request Parameters

- post_id (string) REQUIRED
  sample: YwOo_gZqCACXbM0UAAAAAA==
  desc: <p>A unique identifier for Shopee videos.</p>
- metric_name (string) REQUIRED
  sample: Likes
  desc: <p>The name of metric that require obtaining trend data. Applicable values:&nbsp;</p><p>Views, Likes, Comments, Shares, FollowersGrowth, PlacedOrders,

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  metric_trend (object): <p>The type of metric_trend is a map. The key is date (in millisecond timestamp format), and the value is the number cor

## Response Sample

```json
{
	"error": "",
	"message": "",
	"response": {
		"metric_trend": {
			"1763312400000": 0,
			"1762016400000": 0,
			"1762448400000": 0,
			"1762880400000": 0,
			"1761930000000": 0,
			"1762362000000": 0,
			"1762794000000": 4,
			"1763226000000": 0,
			"1763053200000": 0,
			"1761757200000": 0,
			"1762189200000": 0,
			"1762621200000": 0,
			"1761843600000": 0,
			"1762275600000": 0,
			"1762707600000": 0,
			"1763139600000": 0,
			"1762102800000": 0,
			"1762534800000": 0,
			"1762966800000": 0,
			"1761670800000": 39
		}
	},
	"request_id": "6102a51a-76e9-400e-b639-ef443b8a25f8"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/video/get_video_detail_metric_trend?access_token=access_token&metric_name=Likes&partner_id=partner_id&post_id=YwOo_gZqCACXbM0UAAAAAA%3D%3D&sign=sign&timestamp=timestamp&user_id=user_id")
.asString();
```
