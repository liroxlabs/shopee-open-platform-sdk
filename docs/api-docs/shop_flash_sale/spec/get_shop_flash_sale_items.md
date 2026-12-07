# v2.shop_flash_sale.get_shop_flash_sale_items

method: GET  path: /api/v2/shop_flash_sale/get_shop_flash_sale_items

## Request Parameters

- flash_sale_id (int64) REQUIRED
- offset (int64) REQUIRED
  desc: <pre>min=0,max=1000</pre>
- limit (int64) REQUIRED
  desc: <pre>min=1,max=100</pre>

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.</p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
response (object): 
  total_count (int64): 
  models (object[]): <p>If the item has variation, the infomation of model will be in this field</p>
    item_id (int64): 
    model_id (int64): 
    model_name (string): 
    status (int32): <p>the status of model in shop flash sale</p><p>0: disable<br /></p><p>1: enable</p><p>2: delete</p><p>4: system_rejecte
    original_price (float): 
    input_promotion_price (float): <p>promotion price without tax</p>
    promotion_price_with_tax (float): <p>promotion price with tax<br /></p>
    purchase_limit (int64): <p>0 means NO LIMIT</p>
    campaign_stock (int64): 
    stock (int64): <p>Active inventory<br /></p>
    reject_reason (string): <p>if the status is 4 or 5, this field will show the reason why this model was rejected</p>
    unqualified_conditions (object): <p>if the model doesn't meet a criteria, will show the detail in this field<br /></p>
      unqualified_code (int32): 
      unqualified_msg (string): 
  item_info (object[]): 
    item_id (int64): 
    item_name (string): 
    status (int32): <p>item status</p><p><br /></p><p>0: Deleted<br />1: Normal<br /></p><p>2: reviewing</p><p>3: banned</p><p>4: invalid</p
    image (string): <p>item image</p>
    item_status (int32): <p>the status of item in shop flash sale.&nbsp;If the item has variation, this field will be empty</p><p>0: disable<br /
    original_price (float): <p>original price of item, if the item has variation, this field will be empty</p>
    input_promotion_price (float): <p>promotion price without tax of item, if the item has variation, this field will be empty</p>
    promotion_price_with_tax (float): <p>promotion price with tax of item,&nbsp;if the item has no variation, this field will has value</p>
    purchase_limit (int64): <p>0 means NO LIMIT</p><p><br /></p><p>purchase limit of item,&nbsp;if the item has variation, this field will be empty<
    campaign_stock (int64): <p>campaign stock of item,&nbsp;if the item has no variation, this field will has value</p>
    stock (int64): <p>Active inventory&nbsp;of item,&nbsp;if the item has no variation, this field will has value</p>
    reject_reason (string): <p>if the item_status is 4 or 5, this field will show the reason why this item was rejected</p><p><br /></p><p>if the it
    unqualified_conditions (object): <p>if the item doesn't meet a criteria, will show the detail in this field</p><p><br /></p><p>if the item has variation,
      unqualified_code (int32): 
      unqualified_msg (string): 

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "688cd3b6725f12caadbe1e8e804c5041",
    "response": {
        "item_info": [
            {
                "image": "08b3fc410c8eaa7e3f52b06b486a8658",
                "item_id": 3744623870,
                "item_name": "platform sale product - 1723605523",
                "status": 1
            },
            {
                "image": "sg-11134201-7rbk0-lz7jo094tt1ubf",
                "item_id": 3744624265,
                "item_name": "2 Var diff price",
                "status": 1
            }
        ],
        "models": [
            {
                "campaign_stock": 2,
                "input_promotion_price": 69.3,
                "item_id": 3744623870,
                "model_id": 5414485721,
                "model_name": "Yellow",
                "original_price": 77,
                "promotion_price_with_tax": 75.54,
                "purchase_limit": 0,
                "reject_reason": "",
                "status": 1,
                "stock": 909
            },
            {
                "campaign_stock": 1234,
                "input_promotion_price": 1803.6,
                "item_id": 3744624265,
                "model_id": 438069048,
                "model_name": "tesr,33",
                "original_price": 2004,
                "promotion_price_with_tax": 1965.92,
                "purchase_limit": 0,
                "reject_reason": "",
                "status": 1,
                "stock": 0
            },
            {
                "campaign_stock": 1234,
                "input_promotion_price": 1800.9,
                "item_id": 3744624265,
                "model_id": 438069049,
                "model_name": "tes,22",
                "original_price": 2001,
                "promotion_price_with_tax": 1962.98,
                "purchase_limit": 0,
                "reject_reason": "",
                "status": 1,
                "stock": 0
            },
            {
                "campaign_stock": 1234,
                "input_promotion_price": 1801.8,
                "item_id": 3744624265,
                "model_id": 438069050,
                "model_name": "tes,33",
                "original_price": 2002,
                "promotion_price_with_tax": 1963.96,
                "purchase_limit": 0,
                "reject_reason": "",
                "status": 0,
                "stock": 1234
            },
            {
                "campaign_stock": 1234,
                "input_promotion_price": 1802.7,
                "item_id": 3744624265,
                "model_id": 438069051,
                "model_name": "tesr,22",
                "original_price": 2003,
                "promotion_price_with_tax": 1964.94,
                "purchase_limit": 0,
                "reject_reason": "",
                "status": 0,
                "stock": 1234
            }
        ],
        "total_count": 2
    }
}
```
