# v2.logistics.delete_special_operating_hour

method: POST  path: /api/v2/logistics/delete_special_operating_hour

## Request Parameters

- name (string) REQUIRED
  sample: 3.3 Campaign
  desc: <p>Name of the special operating hour which can be retrieved from v2.logistics.get_operating_hours</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>

## Response Sample

```json
{
	"message": "-",
	"error": "-"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/delete_special_operating_hour?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"name\": \"3.3 Campaign\"
}")
.asString();
```
