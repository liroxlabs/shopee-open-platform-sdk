# v2.ams.edit_affiliate_list_of_targeted_campaign

method: POST  path: /api/v2/ams/edit_affiliate_list_of_targeted_campaign

## Request Parameters

- campaign_id (int64) REQUIRED
  sample: 101
  desc: <p>Campaign id for update.</p>
- edit_type (string) REQUIRED
  sample: add
  desc: <p>Edit type. Applicable values:</p><p>add<br />delete<br /></p>
- affiliate_list (object[]) REQUIRED
  desc: <p>The list of affiliates to be modified.</p>
    - affiliate_id (int64) REQUIRED
      sample: 11301234567
      desc: <p>The unique key for affiliate.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Successful elements will not be returned.&nbsp;</p><p>If error and message are not empty, it means that all settings 
  fail_affiliate_list (object[]): <p>Failed Affiliate List.</p>
    affiliate_id (int64): <p>The unique key for affiliate.</p>
    fail_error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
    fail_message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"fail_affiliate_list": []
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/ams/edit_affiliate_list_of_targeted_campaign?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"affiliate_list\": [
      {
         \"affiliate_id\": 11301234567
      }
   ],
   \"campaign_id\": 101,
   \"edit_type\": \"add\"
}")
.asString();
```
