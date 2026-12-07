# v2.livestream.get_item_list

method: GET  path: /api/v2/livestream/get_item_list

## Request Parameters

- session_id (int64) REQUIRED
  sample: 6236215
  desc: <p>The identifier of livestream session.</p>
- offset (int32) REQUIRED
  sample: 0
  desc: <p>Specifies the starting entry of data to return in the current call. Default is 0, if data is more than one page, the offset can be some entry to st
- page_size (int32) REQUIRED
  sample: 10
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  more (boolean): <p>This is to indicate whether the list is more than one page. If this value is true, you may want to continue to check 
  next_offset (int64): <p>If more is true, this value need set to next request offset.</p>
  list (object[]): 
    item_no (int64): <p>The order of this item in the shopping bag of current session, start from 1.</p>
    item_id (int64): <p>Shopee's unique identifier for an item.</p>
    shop_id (int64): <p>The shop id of this item.</p>
    name (string): <p>Name of the item in local language.<br /></p>
    image_url (string): <p>The image url of this item.</p>
    price_info (object): 
      currency (string): <p>The three-digit code representing the currency unit used for the item.</p>
      current_price (float): <p>The current price of the item in the listing currency. If product under an ongoing promotion, current_price will be t
      original_price (float): <p>The original price of the item in the listing currency.</p>
    affiliate_info (object): 
      commission_rate (float): <p>The commission rate that the streamer can get, for example, 0.1 means 10%.</p>
      is_campaign (boolean): <p>Whether participate in a campaign project (generally, the commission will be higher)</p>
      campaign_mcn_name (string): <p>MCN agency that initiated this campaign</p>
      campaign_start_time (int64): <p>Campaign start time, it's unix timestamp in seconds.</p>
      campaign_end_time (int64): <p>Campaign end time, it's unix timestamp in seconds.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "ae9e59cf358b59d7f940552176cb9d01",
	"response": {
		"more": true,
		"next_offset": 0,
		"list": [
			{
				"item_no": 1,
				"item_id": 123,
				"shop_id": 123,
				"name": "test",
				"image_url": "https://cf.shopee.sg/file/id-11134104-7r98o-m9pjrv63z8lxe7",
				"price_info": {
					"currency": "SGD",
					"current_price": 100,
					"original_price": 120
				},
				"affiliate_info": {
					"commission_rate": 0.1,
					"is_campaign": true,
					"campaign_mcn_name": "test",
					"campaign_start_time": 1735870969,
					"campaign_end_time": 1735870969
				}
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/livestream/get_item_list?access_token=access_token&offset=0&page_size=10&partner_id=partner_id&session_id=6236215&sign=sign&timestamp=timestamp&user_id=user_id")
.asString();
```
