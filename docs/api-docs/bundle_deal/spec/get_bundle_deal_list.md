# v2.bundle_deal.get_bundle_deal_list

method: GET  path: /api/v2/bundle_deal/get_bundle_deal_list

## Request Parameters

- page_size (int32) REQUIRED
  sample: 100
  desc: Data paging, representing the data size of each page, the maximum is 1000, the default is 20
- time_status (int32) REQUIRED
  sample: 2
  desc: The Status of bundle deal，all=1；upcoming=2；ongoing=3，expired=4 , the default is 1
- page_no (int32) REQUIRED
  sample: 1
  desc: Data paging, represents the page number, starting from 1, the default is 1

## Response Parameters

error (string): Error code
message (string): The description of error code
request_id (string): The identifier of the API request for error tracking
response (object): 
  bundle_deal_list (object[]): The list of bundle deal id
    bundle_deal_id (int32): Shopee's unique identifier for a bundle deal activity.
    name (string): Title of the bundle deal
    start_time (timestamp): The time when bundle deal activity start.
    end_time (timestamp): The time when bundle deal activity end.
    bundle_deal_rule (object): 
      rule_type (int32): The bundle deal rule type：FIX_PRICE = 1 ；DISCOUNT_PERCENTAGE = 2； DISCOUNT_VALUE = 3
      discount_value (float): The deducted price when when buying a bundle deal. Need to input it when the bundle deal rule type is 3
      fix_price (float): The amount of the buyer needs to spend to purchase a bundle deal. Need to input it when the bundle deal rule type is 1
      discount_percentage (int32): The discount that the buyer can get when buying a bundle deal. Need to input it when the bundle deal rule type is 2
      min_amount (int32): The quantity of items that need buyer to combine purchased
      additional_tiers (object[]): <p>Use to create tiered discount for bundle deals, a max of 2 additional tiers are allowed to create bundle deals like b
        min_amount (int32): <p>The quantity of items that the buyers need to purchase for additional tier<br /></p>
        fix_price (float): <p>The bundle price when the buyers purchase a bundle deal for additional tiers. Need to input it when the bundle deal r
        discount_value (float): <p>The bundle deal discount amount the buyer can save when purchasing a bundle deal. Need to input it when the bundle de
        discount_percentage (int32): <p>The bundle deal discount% that the buyer can get when buying a bundle deal for additional tiers. Need to input it whe
    purchase_limit (int32): Maximum number of bundle deals that can be bought by a buyer.
  more (boolean): this field shows whether there are more bundle deals in next page or not

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"request_id": "d929c6ca9b4dbff5ed8fb33bb45c30a8",
	"response": {
		"bundle_deal_list": [
			{
				"bundle_deal_id": 1111432,
				"name": "Bundle Deal Test",
				"start_time": 1655654412,
				"end_time": 1658246412,
				"bundle_deal_rule": {
					"rule_type": 1,
					"discount_value": 11,
					"fix_price": 11,
					"discount_percentage": 33,
					"min_amount": 123,
					"additional_tiers": [
						{
							"min_amount": 123,
							"fix_price": 11,
							"discount_value": 11,
							"discount_percentage": 33
						}
					]
				},
				"purchase_limit": 6
			}
		],
		"more": true
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/bundle_deal/get_bundle_deal_list?access_token=access_token&page_no=1&page_size=100&partner_id=partner_id&shop_id=shop_id&sign=sign&time_status=2&timestamp=timestamp")
.asString();
```
