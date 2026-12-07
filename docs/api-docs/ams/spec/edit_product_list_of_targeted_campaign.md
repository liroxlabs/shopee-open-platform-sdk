# v2.ams.edit_product_list_of_targeted_campaign

method: POST  path: /api/v2/ams/edit_product_list_of_targeted_campaign

## Request Parameters

- campaign_id (int64) REQUIRED
  sample: 101
  desc: <p>Campaign id for update.</p>
- edit_type (string) REQUIRED
  sample: add
  desc: <p>Edit type. Applicable values:&nbsp;</p><p>add<br />delete<br />update<br /></p>
- item_list (object[]) REQUIRED
  desc: <p>The list of items to be modified.</p>
    - item_id (int64) REQUIRED
      sample: 101
      desc: <p>Item ID.</p>
    - rate (float) REQUIRED
      sample: 1.1
      desc: <p>Commission rate of current item, 1.1 means 1.1%, support two decimal places.<br /></p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Successful elements will not be returned.&nbsp;</p><p>If error and message are not empty, it means that all settings 
  fail_item_list (object[]): <p>Failed Item List.</p>
    item_id (int64): <p>Item ID.</p>
    fail_error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
    fail_message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"fail_item_list": []
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/ams/edit_product_list_of_targeted_campaign?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"campaign_id\": 101,
   \"edit_type\": \"add\",
   \"item_list\": [
      {
         \"item_id\": 101,
         \"rate\": 1.1
      }
   ]
}")
.asString();
```
