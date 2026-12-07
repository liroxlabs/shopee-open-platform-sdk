# v2.ams.get_performance_data_update_time

method: GET  path: /api/v2/ams/get_performance_data_update_time

## Request Parameters

- marker_type (string) REQUIRED
  sample: AmsMarker
  desc: <p>Marker type. Applicable values:&nbsp;</p><p>- AmsMarker: Used to query the data update date for ams metrics.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p><p>&lt;path&gt;&lt;/path&gt;&lt;path&gt;&lt;/path&gt;<br /><
response (object): 
  last_report_date (string): <p>The latest date of AMS dashboard data metrics update.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"last_report_date": "2025-08-19"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/get_performance_data_update_time?access_token=access_token&marker_type=AmsMarker&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
