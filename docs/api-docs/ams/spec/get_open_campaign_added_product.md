# v2.ams.get_open_campaign_added_product

method: GET  path: /api/v2/ams/get_open_campaign_added_product

## Request Parameters

- page_size (int32) REQUIRED
  sample: 20
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 
- cursor (string) REQUIRED
  sample: 1234,5678
  desc: <p>Specifies the starting entry of data to return in the current call. Default is "" or not passed. If data is more than one page, the cursor can be s
- sort_by (string) REQUIRED
  sample: commission_rate
  desc: <p>Use this field to specify which field to use to sort the returned item list. Sort by update_time and commission_id in descending order by default.&
- search_type (string) REQUIRED
  sample: ITEM_NAME
  desc: <p>Search type: ITEM_NAME or ITEM_ID</p>
- search_content (string) REQUIRED
  sample: test
  desc: <p>Search for item_name or item_id, item_id should be split by comma and at most 50 items.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  item_list (object[]): 
    item_id (int64): <p>Item ID</p>
    item_name (string): <p>Item Name</p>
    campaign_id (int64): <p>Campaign ID</p>
    campaign_status (string): <p>Campaign Status:&nbsp;</p><p>Upcoming</p><p>Ongoing</p><p>Terminating</p>
    commission_rate (float): <p>Commission Rate, 1.1 means 1.1%, support two decimal places</p>
    period_start_time (timestamp): <p>Period Start Time</p>
    period_end_time (timestamp): <p>Period End Time, if get 32503651199 (2999-12-31 23:59:59), it means no limit</p>
    pending_terminated_time (timestamp): <p>Pending Terminated Time</p>
    commission_protection_list (object[]): <p>Commission Protection List</p>
      commission_rate (float): <p>Commission Rate,&nbsp;1.1 means 1.1%, support two decimal places</p>
      protection_period_end_time (timestamp): <p>Protection Period End Time</p>
    max_commission_rate_current_day (float): <p>Max Commission Rate Current Day,&nbsp;1.1 means 1.1%, support two decimal places</p>
  total_count (int32): <p>Total number of items that match the condition</p>
  cursor (string): <p>Pass the content in the next request as cursor to get the next page data</p>
  has_more (boolean): <p>This is to indicate whether the item list is more than one page. If this value is true, you may want to continue to c

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"item_list": [
			{
				"item_id": 123,
				"item_name": "test",
				"campaign_id": 123,
				"campaign_status": "Ongoing",
				"commission_rate": 1.11,
				"period_start_time": 1735660800,
				"period_end_time": 1735660800,
				"pending_terminated_time": 1735660800,
				"commission_protection_list": [
					{
						"commission_rate": 1.21,
						"protection_period_end_time": 1735660800
					}
				],
				"max_commission_rate_current_day": 1.21
			}
		],
		"total_count": 1000,
		"cursor": "1234,5678",
		"has_more": true
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/get_open_campaign_added_product?access_token=access_token&cursor=1234%2C5678&page_size=20&partner_id=partner_id&search_content=test&search_type=ITEM_NAME&shop_id=shop_id&sign=sign&sort_by=commission_rate&timestamp=timestamp")
.asString();
```
