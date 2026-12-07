# v2.ams.get_targeted_campaign_settings

method: GET  path: /api/v2/ams/get_targeted_campaign_settings

## Request Parameters

- campaign_id (int64) REQUIRED
  sample: 101
  desc: <p>Campaign id for query.</p><p><br /></p><p>Note: For campaigns with campaign_source = ShopeeManaged, cannot be queried for details through this API.

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  campaign_name (string): <p>The name of the current campaign.</p>
  commission_status (string): <p>Campaign Status:&nbsp;</p><p>Upcoming<br />Ongoing<br />Ended<br />Cancelled<br />Draft<br />Terminating<br />Termina
  period_start_time (timestamp): <p>The start time of the current campaign.</p>
  period_end_time (timestamp): <p>The end time of the current campaign, if get 32503651199 (2999-12-31 23:59:59), it means no limit.</p>
  is_set_budget (boolean): <p>Has the current campaign set a budget.</p><p><br /></p><p>Note: TH not supported</p>
  budget (float): <p>The budget of the current campaign.</p><p><br /></p><p>Note: TH not supported</p>
  budget_cost (float): <p>The budget already spent on the current campaign.</p><p><br /></p><p>Note: TH not supported</p>
  seller_message (string): <p>The message displayed to affiliates.</p>
  pending_terminated_time (timestamp): <p>Pending Terminated Time.</p>
  affiliate_list (object[]): <p>The&nbsp;list of affiliates associated with the current campaign.</p>
    affiliate_id (int64): <p>The unique key for affiliate, can call v2.ams.query_affiliate_list to get affiliate details.</p>
  item_list (object[]): <p>The&nbsp;list of items associated with the current campaign.</p>
    item_id (int64): <p>Item ID.</p>
    item_name (string): <p>Item Name.</p>
    rate (float): <p>Commission rate of current item, 1.1 means 1.1%, support two decimal places.</p>
    max_commission_rate_current_day (float): <p>Max Commission Rate Current Day,&nbsp;1.1 means 1.1%, support two decimal places.</p>
    commission_protection_list (object[]): <p>Commission Protection List.</p>
      commission_rate (float): <p>Commission Rate,&nbsp;1.1 means 1.1%, support two decimal places.</p>
      protection_period_end_time (timestamp): <p>Protection Period End Time.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"campaign_name": "campaign name",
		"commission_status": "Ongoing",
		"period_start_time": 1735660800,
		"period_end_time": 32503651199,
		"is_set_budget": true,
		"budget": 10000,
		"budget_cost": 500.5,
		"seller_message": "Hello, pleasant cooperation.",
		"pending_terminated_time": 1735660800,
		"affiliate_list": [
			{
				"affiliate_id": 11301234567
			}
		],
		"item_list": [
			{
				"item_id": 101,
				"item_name": "item a",
				"rate": 1.1,
				"max_commission_rate_current_day": 1.1,
				"commission_protection_list": [
					{
						"commission_rate": 1.1,
						"protection_period_end_time": 1735660800
					}
				]
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/get_targeted_campaign_settings?access_token=access_token&campaign_id=101&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
