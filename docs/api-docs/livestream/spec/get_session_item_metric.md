# v2.livestream.get_session_item_metric

method: GET  path: /api/v2/livestream/get_session_item_metric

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

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  more (boolean): <p>This is to indicate whether the list is more than one page. If this value is true, you may want to continue to check 
  next_offset (int32): <p>If more is true, this value need set to next request offset.</p>
  list (object[]): 
    item (object): 
      item_id (int64): <p>Shopee's unique identifier for an item.<br /></p>
      shop_id (int64): <p>The shop id of the item.</p>
      name (string): <p>Name of the item in local language.<br /></p>
      image_url (string): <p>The image url of the item.</p>
      price_info (object): 
        currency (string): <p>The three-digit code representing the currency unit used for the item.<br /></p>
        current_price (float): <p>The current price of the item in the listing currency. If product under an ongoing promotion, current_price will be t
        original_price (float): <p>The original price of the item in the listing currency.<br /></p>
    metric (object): 
      item_clicks (int64): <p>Number of product clicks.</p>
      atc (int64): <p>Number of "Add To Cart" button clicked for all products in the orange bag during livestream.<br /></p>
      sold_items (int64): <p>Number of product sold.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "e3e3e7f3360690a5b55f0689f8a4e801",
	"response": {
		"more": true,
		"next_offset": 10,
		"list": [
			{
				"item": {
					"item_id": 1,
					"shop_id": 1,
					"name": "test item",
					"image_url": "-",
					"price_info": {
						"currency": "SGD",
						"current_price": 100,
						"original_price": 120
					}
				},
				"metric": {
					"item_clicks": 1,
					"atc": 1,
					"sold_items": 1
				}
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/livestream/get_session_item_metric?access_token=access_token&offset=0&page_size=10&partner_id=partner_id&session_id=6236215&sign=sign&timestamp=timestamp&user_id=user_id")
.asString();
```
