# v2.livestream.get_show_item

method: GET  path: /api/v2/livestream/get_show_item

## Request Parameters

- session_id (int64) REQUIRED
  sample: 6236215
  desc: <p>The identifier of livestream session.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  has_show_item (boolean): <p>Whether has the showing item.</p>
  item (object): 
    item_no (int64): <p>The order of this item in the shopping bag of current session, start from 1. Only return item_no when showing item is
    item_id (int64): <p>Shopee's unique identifier for an item.</p>
    shop_id (int64): <p>The shop id of this item.</p>
    name (string): <p>Name of the item in local language.<br /></p>
    image_url (string): <p>The image url of this item.</p>
    price_info (object): 
      currency (string): <p>The three-digit code representing the currency unit used for the item.</p>
      current_price (float): <p>The current price of the item in the listing currency. If product under an ongoing promotion, current_price will be t
      original_price (float): <p>The original price of the item in the listing currency.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "ae9e59cf358b59d7f940552176cb9d01",
	"response": {
		"has_show_item": true,
		"item": {
			"item_no": 1,
			"item_id": 123,
			"shop_id": 123,
			"name": "test",
			"image_url": "https://cf.shopee.sg/file/id-11134104-7r98o-m9pjrv63z8lxe7",
			"price_info": {
				"currency": "SGD",
				"current_price": 100,
				"original_price": 120
			}
		}
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/livestream/get_show_item?access_token=access_token&partner_id=partner_id&session_id=6236215&sign=sign&timestamp=timestamp&user_id=user_id")
.asString();
```
