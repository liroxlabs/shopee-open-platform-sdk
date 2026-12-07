# v2.bundle_deal.add_bundle_deal

method: POST  path: /api/v2/bundle_deal/add_bundle_deal

## Request Parameters

- rule_type (int32) REQUIRED
  sample: 1
  desc: The bundle deal rule type：FIX_PRICE = 1 ；DISCOUNT_PERCENTAGE = 2； DISCOUNT_VALUE = 3
- discount_value (float) REQUIRED
  sample: 11.0
  desc: The deducted price when when buying a bundle deal. Need to input it when the bundle deal rule type is 3
- fix_price (float) REQUIRED
  sample: 11.0
  desc: The amount of the buyer needs to spend to purchase a bundle deal. Need to input it when the bundle deal rule type is 1
- discount_percentage (int32) REQUIRED
  sample: 33
  desc: The discount that the buyer can get when buying a bundle deal. Need to input it when the bundle deal rule type is 2
- min_amount (int32) REQUIRED
  sample: 1
  desc: The quantity of items that need buyer to combine purchased
- start_time (timestamp) REQUIRED
  sample: 1600000000
  desc: The time when bundle deal activity start.The start time must be later than current time.
- end_time (timestamp) REQUIRED
  sample: 1610000000
  desc: The time when bundle deal activity end. The end time must be 1 hour later than start time.
- name (string) REQUIRED
  sample: bundle name
  desc: Title of the bundle deal
- purchase_limit (int32) REQUIRED
  sample: 3
  desc: Maximum number of bundle deals that can be bought by a buyer.
- additional_tiers (object[]) REQUIRED
  desc: <p>Use to create tiered discount for bundle deals, a max of 2 additional tiers are allowed to create.</p><p>the rule of multiple tiers needs to follow
    - min_amount (int32) REQUIRED
      sample: 100
      desc: <p>The quantity of items that the buyers need to purchase for additional tier<br /></p>
    - fix_price (float) REQUIRED
      sample: 100.00
      desc: <p>The bundle price when the buyers purchase a bundle deal for additional tiers. Need to input it when the bundle deal rule type is 1.<br /></p>
    - discount_value (float) REQUIRED
      sample: 20.00
      desc: <p>The bundle deal discount amount the buyer can save when purchasing a bundle deal. Need to input it when the bundle deal rule type is 3<br /></p>
    - discount_percentage (int32) REQUIRED
      sample: 20
      desc: <p>The bundle deal discount% that the buyer can get when buying a bundle deal for additional tiers. Need to input it when the bundle deal rule type is

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier of the API request for error tracking
response (object): 
  bundle_deal_id (int32): Shopee's unique identifier for a bundle deal activity.

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"request_id": "b41cb9d4eff03a708347d69abcd4c63d",
	"response": {
		"bundle_deal_id": 11111
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://open.admin.shopee.io/api/v2/bundle_deal/add_bundle_deal?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"additional_tiers\": [
      {
         \"discount_percentage\": 20,
         \"discount_value\": 20,
         \"fix_price\": 100,
         \"min_amount\": 100
      }
   ],
   \"discount_percentage\": 33,
   \"discount_value\": 11,
   \"end_time\": 1610000000,
   \"fix_price\": 11,
   \"min_amount\": 1,
   \"name\": \"bundle name\",
   \"purchase_limit\": 3,
   \"rule_type\": 1,
   \"start_time\": 1600000000
}")
.asString();
```
