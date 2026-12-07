# v2.bundle_deal.update_bundle_deal

method: POST  path: /api/v2/bundle_deal/update_bundle_deal

## Request Parameters

- rule_type (int32) REQUIRED
  sample: 1
  desc: The bundle deal rule type：FIX_PRICE = 1 ；DISCOUNT_PERCENTAGE = 2； DISCOUNT_VALUE = 3
- discount_value (float) REQUIRED
  sample: 11.0
  desc: The deducted price when when buying a bundle deal. Need to input it when the bundle deal rule type is 3
- fix_price (float) REQUIRED
  sample: 11.0
  desc: The amount of the buyer needs to spend to purchase a bundle deal.Need to input it when the bundle deal rule type is 1
- discount_percentage (int32) REQUIRED
  sample: 33
  desc: The discount that the buyer can get when buying a bundle deal. Need to input it when the bundle deal rule type is 2
- min_amount (int32) REQUIRED
  sample: 123
  desc: The quantity of items that need buyer to combine purchased
- start_time (timestamp) REQUIRED
  sample: 1655654412
  desc: The time when bundle deal activity start.The start time must be later than current time.
- end_time (timestamp) REQUIRED
  sample: 1658246412
  desc: The time when bundle deal activity end. The end time must be later than current time.
- name (string) REQUIRED
  sample: bundle name
  desc: Title of the bundle deal
- purchase_limit (int32) REQUIRED
  sample: 3
  desc: Maximum number of bundle deals that can be bought by a buyer.
- bundle_deal_id (int32) REQUIRED
  sample: 6833
  desc: Shopee's unique identifier for a bundle deal activity.
- additional_tiers (object) REQUIRED
  desc: <p>Use to create tiered discount for bundle deals, a max of 2 additional tiers are allowed to create bundle deals like buy 2 get 10% off, buy 3 for 15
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

error (string): Error code
message (string): The description of error code
request_id (string): The identifier of the API request for error tracking
response (object): 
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

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "2cda1f9c9b44449aedbc11dwer3ced242",
    "response": {
        "bundle_deal_id": 6833,
        "name": "bundle name",
        "start_time":1655654412,
        "end_time": 1658246412,
        "bundle_deal_rule": {
            "rule_type": 1, 
            "discount_value": 11.0,
            "fix_price": 11.0,
            "discount_percentage": 33, 
            "min_amount": 123         
        },
        "purchase_limit": 3
    }
}
```
