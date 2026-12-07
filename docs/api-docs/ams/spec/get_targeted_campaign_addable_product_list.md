# v2.ams.get_targeted_campaign_addable_product_list

method: GET  path: /api/v2/ams/get_targeted_campaign_addable_product_list

## Request Parameters

- page_size (int32) REQUIRED
  sample: 20
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 
- cursor (string) REQUIRED
  sample: abcd
  desc: <p>Specifies the starting entry of data to return in the current call. Default is "" or not passed. If data is more than one page, the cursor can be s
- sort_by (string) REQUIRED
  sample: -sales
  desc: <p>Use this field to specify which field to use to sort the returned item list. Available values:<br />-sales: Sort by sales in descending order (defa
- search_type (string) REQUIRED
  sample: ITEM_ID
  desc: <p>Search type: ITEM_NAME or ITEM_ID, used with search_content.</p>
- search_content (string) REQUIRED
  sample: 101,102
  desc: <p>Search by item name or item ID, item_id should be split by comma and at most 50 items.</p><p>Please specify search_type for it to be effective, oth

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  item_list (object[]): <p>Item list.</p>
    item_id (int64): <p>The unique key for item.</p>
    item_name (string): <p>The name of the current item.</p>
    sales (int64): <p>The sold of the current item.</p>
    display_price (string): <p>The display_price of the current item.</p>
    stock (int64): <p>The stock of the current item.</p>
    is_in_blacklist (boolean): <p>Is the current item in the blacklist.</p>
  total_count (int32): <p>The total count of items that meet the query criteria.</p>
  cursor (string): <p>Pass the content in the next request as cursor to get the next page data.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"item_list": [
			{
				"item_id": 101,
				"item_name": "item a",
				"sales": 1554,
				"display_price": "95250",
				"stock": 20,
				"is_in_blacklist": false
			}
		],
		"total_count": 20,
		"cursor": "abcd"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/get_targeted_campaign_addable_product_list?access_token=access_token&cursor=abcd&page_size=20&partner_id=partner_id&search_content=101%2C102&search_type=ITEM_ID&shop_id=shop_id&sign=sign&sort_by=-sales&timestamp=timestamp")
.asString();
```
