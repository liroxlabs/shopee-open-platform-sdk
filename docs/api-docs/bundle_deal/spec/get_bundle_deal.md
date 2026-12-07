# v2.bundle_deal.get_bundle_deal

method: GET  path: /api/v2/bundle_deal/get_bundle_deal

## Request Parameters

- bundle_deal_id (int32) REQUIRED
  sample: 113891
  desc: Shopee's unique identifier for a bundle deal activity.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier of the API request for error tracking
response (object): Detail informations you are querying.
  bundle_deal_id (int32): Shopee's unique identifier for a bundle deal activity.
  name (string): Title of the bundle deal
  start_time (timestamp): The time when bundle deal activity start.
  end_time (timestamp): The time when bundle deal activity end.
  bundle_deal_rule (object): 
    rule_type (int32): The bundle deal rule type：FIX_PRICE = 1 ；DISCOUNT_PERCENTAGE = 2； DISCOUNT_VALUE = 3
    discount_value (float): The deducted price when when buying a bundle deal.Need to input it when the bundle deal rule type is 3
    fix_price (float): The amount of the buyer needs to spend to purchase a bundle deal. Need to input it when the bundle deal rule type is 1
    discount_percentage (int32): The discount that the buyer can get when buying a bundle deal. Need to input it when the bundle deal rule type is 2
    min_amount (int32): The quantity of items that need buyer to combine purchased
    additional_tiers (object): <p>Use to create tiered discount for bundle deals, a max of 2 additional tiers are allowed to create bundle deals like b
      min_amount (int32): <p>The quantity of items that the buyers need to purchase for additional tier<br /></p>
      fix_price (float): <p>The bundle price when the buyers purchase a bundle deal for additional tiers. Need to input it when the bundle deal r
      discount_value (float): <p>The bundle deal discount amount the buyer can save when purchasing a bundle deal. Need to input it when the bundle de
      discount_percentage (int32): <p>The bundle deal discount% that the buyer can get when buying a bundle deal for additional tiers. Need to input it whe
  purchase_limit (int32): Maximum number of bundle deals that can be bought by a buyer.

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"request_id": "d929c6ca9b4dbff5ed8fb33bb45c30a8",
	"response": {
		"bundle_deal_id": 113891,
		"name": "Bundle Deal Test",
		"start_time": 1655654412,
		"end_time": 1658246412,
		"bundle_deal_rule": {
			"rule_type": 1,
			"discount_value": 11,
			"fix_price": 11,
			"discount_percentage": 33,
			"min_amount": 2,
			"additional_tiers": {
				"min_amount": 2,
				"fix_price": 11,
				"discount_value": 11,
				"discount_percentage": 33
			}
		},
		"purchase_limit": 6
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/bundle_deal/get_bundle_deal?access_token=access_token&bundle_deal_id=113891&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
