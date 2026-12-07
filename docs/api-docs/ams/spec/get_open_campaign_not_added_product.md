# v2.ams.get_open_campaign_not_added_product

method: GET  path: /api/v2/ams/get_open_campaign_not_added_product

## Request Parameters

- page_size (int32) REQUIRED
  sample: 20
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 
- cursor (string) REQUIRED
  sample: 1234,5678
  desc: <p>Specifies the starting entry of data to return in the current call. Default is "" or not passed. If data is more than one page, the cursor can be s
- sort_by (string) REQUIRED
  sample: -sales
  desc: <p>Use this field to specify which field to use to sort the returned item list.&nbsp;Available values:<br />-sales: Sort by sales in descending order 
- search_type (string) REQUIRED
  sample: ITEM_NAME
  desc: <p>Search&nbsp;type: ITEM_ID or&nbsp;ITEM_NAME</p>
- search_content (string) REQUIRED
  sample: test
  desc: <p>Search for item name or item id. item id should be split by comma and at most 50 items. When search_content is passed, search_type is required.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  item_list (object[]): 
    item_id (int64): <p>Item ID</p>
    item_name (string): <p>Item name</p>
    sales (int64): <p>Item sales</p>
    display_price (string): <p>Item display price</p>
    stock (int64): <p>Item stock</p>
    is_in_blacklist (boolean): <p>If item is in blacklist, it cannot set up&nbsp;open&nbsp;campaign</p>
    with_open_campaign (boolean): <p>If item already has open campaign, it cannot set up another open campaign</p><p>The item list may be delayed, so it i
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
				"sales": 123,
				"display_price": "29.12",
				"stock": 19999,
				"is_in_blacklist": false,
				"with_open_campaign": true
			}
		],
		"total_count": 100,
		"cursor": "1234,5678",
		"has_more": true
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/get_open_campaign_not_added_product?access_token=access_token&cursor=1234%2C5678&page_size=20&partner_id=partner_id&search_content=test&search_type=ITEM_NAME&shop_id=shop_id&sign=sign&sort_by=-sales&timestamp=timestamp")
.asString();
```
