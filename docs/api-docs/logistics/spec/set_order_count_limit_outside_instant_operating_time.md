# v2.logistics.set_order_count_limit_outside_instant_operating_time

method: POST  path: /api/v2/logistics/set_order_count_limit_outside_instant_operating_time

## Request Parameters

- is_order_limit_enabled (boolean) REQUIRED
  sample: true
  desc: <p>Whether a daily order count limit is applied to orders outside Instant OPT. Set to false to accept all such orders without restriction.</p>
- order_count_limit (int64) REQUIRED
  sample: 100
  desc: <p>Maximum number of orders accepted outside Instant OPT per day. If the order_count_limit is set to 0, no orders will be accepted outside Instant OPT

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking</p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
response (object): 
  update_result (string): <p>Update results: "succeed" OR "failed"</p>
  is_order_limit_enabled (boolean): <p>Whether a daily order count limit is currently applied to orders outside Instant OPT.</p>
  order_count_limit (int64): <p>The configured daily order count limit. Present only if is_order_limit_enabled&nbsp;= true</p>

## Response Sample

```json
{
	"request_id": "df17f35abb4244938b22a675211dc99c",
	"response": {
		"update_result": "succeed",
		"is_order_limit_enabled": true,
		"order_count_limit": 100
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/set_order_count_limit_outside_instant_operating_time?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"is_order_limit_enabled\": true,
   \"order_count_limit\": 100
}")
.asString();
```
