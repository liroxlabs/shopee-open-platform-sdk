# v2.push.set_app_push_config

method: POST  path: /api/v2/push/set_app_push_config

## Request Parameters

- callback_url (string) REQUIRED
  sample: https://open.shopee.com/
  desc: <p>The callback url of push mechanism. It is the address where the Shopee will send the push message to. If you don't set any callback_url before, thi
- set_push_config_on (int[]) REQUIRED
  sample: [1,2,3,4,5,8,9,10]
  desc: <p>Turn on push config, Shopee will send the push message into the callback url.</p><p>1=Shop authorization for partners</p><p>2=Shop deauthorization 
- set_push_config_off (int[]) REQUIRED
  sample: [6,7,11,12,13]
  desc: <p>Turn off Push config, Shopee won't send the push message into the callback url.</p><p>1=Shop authorization for partners</p><p>2=Shop deauthorizatio
- blocked_shop_id_list (int[]) REQUIRED
  sample: [10010,20020,30030]
  desc: <p>Use this filed to set shops that need to be blocked.Please input no more than 500 shop id.<br /></p>

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
response (object): <p>Detail informations you are querying.<br /></p>
  result (string): <p>Use this field to indicate whether the configuration is set successfully.<br /></p>

## Response Sample

```json
{
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"error": "",
	"message": "",
	"response": {
		"result": "success"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.uat.shopeemobile.com/api/v2/push/set_app_push_config?partner_id=partner_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"blocked_shop_id_list\": [
      10010,
      20020,
      30030
   ],
   \"callback_url\": \"https://open.shopee.com/\",
   \"set_push_config_off\": [
      6,
      7,
      11,
      12,
      13
   ],
   \"set_push_config_on\": [
      1,
      2,
      3,
      4,
      5,
      8,
      9,
      10
   ]
}")
.asString();
```
