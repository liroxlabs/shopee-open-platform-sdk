# v2.ams.get_targeted_campaign_list

method: GET  path: /api/v2/ams/get_targeted_campaign_list

## Request Parameters

- page_size (int32) REQUIRED
  sample: 20
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 
- page_no (int32) REQUIRED
  sample: 1
  desc: <p>Specifies the page number of data to return in the current call. Starting from 1. if data is more than one page, the page_no can be some entry to s
- campaign_id_list (string) REQUIRED
  sample: 101,102,103
  desc: <p>The list of campaign_id for query, different campaign id should be split by comma and at most 50 campaigns.</p>
- campaign_name (string) REQUIRED
  sample: campaign a
  desc: <p>Campaign name for query.</p>
- campaign_status (string) REQUIRED
  sample: Upcoming
  desc: <p>Campaign status for query. Applicable values:&nbsp;</p><p>Upcoming<br />Ongoing<br />Ended<br />Cancelled<br />Draft<br />Terminating<br />Terminat
- period_start_time (timestamp) REQUIRED
  sample: 1735660800
  desc: <p>Campaign period start time for query.</p>
- period_end_time (timestamp) REQUIRED
  sample: 32503651199
  desc: <p>Campaign period end time for query.</p>
- item_id (int64) REQUIRED
  sample: 101
  desc: <p>Item id for query.</p>
- item_name (string) REQUIRED
  sample: product a
  desc: <p>Item name for query.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  total_count (int32): <p>The total count of targeted campaigns that meet the query criteria.</p>
  campaign_list (object[]): <p>Targeted campaign list.</p>
    campaign_id (int64): <p>The unique key for the current campaign.</p>
    campaign_name (string): <p>The name of the current campaign.</p>
    campaign_status (string): <p>Campaign Status:&nbsp;</p><p>Upcoming<br />Ongoing<br />Ended<br />Cancelled<br />Draft<br />Terminating<br />Termina
    campaign_source (string): <p>Source of campaign setup. Applicable values:&nbsp;<br />- ShopeeManaged (Note: You cannot view the details or edit th
    period_start_time (timestamp): <p>The start time of the current campaign.</p>
    period_end_time (timestamp): <p>The end time of the current campaign, if get 32503651199 (2999-12-31 23:59:59), it means no limit</p>
    last_editor (string): <p>The last editor of the current campaign.</p>
    last_edit_time (timestamp): <p>The last edit time of the current campaign.</p>
    affiliate_count (int32): <p>The total count of affiliates associated with the current campaign.</p>
    item_count (int32): <p>The total count of items associated with the current campaign.</p>
    min_rate (float): <p>The min commission rate of the current campaign.</p>
    max_rate (float): <p>The max commission rate of the current campaign.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"total_count": 30,
		"campaign_list": [
			{
				"campaign_id": 101,
				"campaign_name": "campaign a",
				"campaign_status": "Ongoing",
				"campaign_source": "Seller",
				"period_start_time": 1735660800,
				"period_end_time": 32503651199,
				"last_editor": "example@example.com",
				"last_edit_time": 1735660800,
				"affiliate_count": 20,
				"item_count": 20,
				"min_rate": 10,
				"max_rate": 25
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/get_targeted_campaign_list?access_token=access_token&campaign_id_list=101%2C102%2C103&campaign_name=campaign+a&campaign_status=Upcoming&item_id=101&item_name=product+a&page_no=1&page_size=20&partner_id=partner_id&period_end_time=32503651199&period_start_time=1735660800&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
