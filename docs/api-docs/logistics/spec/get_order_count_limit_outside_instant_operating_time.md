# v2.logistics.get_order_count_limit_outside_instant_operating_time

method: GET  path: /api/v2/logistics/get_order_count_limit_outside_instant_operating_time

## Request Parameters


## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking</p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
response (object): 
  is_order_limit_enabled (boolean): <p>Whether a daily order count limit is currently applied to orders outside Instant OPT.</p>
  order_count_limit (int64): <p>The configured daily order count limit. Present only if is_order_limit_enabled&nbsp;= true</p>

## Response Sample

```json
{
	"request_id": "df17f35abb4244938b22a675211dc99c",
	"response": {
		"is_order_limit_enabled": true,
		"order_count_limit": 100
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/logistics/get_order_count_limit_outside_instant_operating_time?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
