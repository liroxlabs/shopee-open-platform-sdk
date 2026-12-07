# v2.discount.get_discount

method: GET  path: /api/v2/discount/get_discount

## Request Parameters

- discount_id (int64) REQUIRED
  sample: 1000029882
  desc: Shopee's unique identifier for a discount activity.
- page_no (int32) REQUIRED
  sample: 1
  desc: Specifies the page number of data to return in the current call. Starting from 1. if data is more than one page, the page_no can be some entry to star
- page_size (int32) REQUIRED
  sample: 50
  desc: Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., per

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier of the API request for error tracking
response (object): Detail informations you are querying.
  status (string): The status of discount promotion
  discount_name (string): Title of the discount.
  item_list (object[]): The items selected in this discount.
    item_id (int64): Shopee's unique identifier for an item.
    item_name (string): Name of the item in local language.
    normal_stock (int32): The current stock quantity of the item.
    item_promotion_stock (int32): <p>The reserved stock of the item. If the item has no variation, this param is necessary.</p>
    item_original_price (float): The original price before discount of the item. If there is variation, this value is 0.
    item_promotion_price (float): The discount price of the item. If there is variation, this value is 0.
    item_inflated_price_of_original_price (float): <p>The original price after tax of item (Only for taxable Shop).</p>
    item_inflated_price_of_promotion_price (float): <p>The discount price after tax of item (Only for taxable Shop).</p>
    item_local_price (float): <p>The local price of item calculated as: Local Price = CB Original Price × Local Adjustment Rate.<br />Reflects the fin
    item_local_promotion_price (float): <p>The local discount price of item calculated as: Local Discount Price = Local Price × Discount Rate.<br />Reflects the
    item_local_price_inflated (float): <p>The local price after tax of item (Only for taxable Shop).</p>
    item_local_promotion_price_inflated (float): <p>The local discount price after tax of item (Only for taxable Shop).</p>
    model_list (object[]): The models belong to this item.
      model_id (int64): Shopee's unique identifier for a variation of an item.
      model_name (string): Name of the variation that belongs to the same item.
      model_normal_stock (int32): The current stock quantity of the variation.
      model_promotion_stock (int32): The reserved stock of the model.
      model_original_price (float): The original price before discount of the variation.
      model_promotion_price (float): The discount price of the variation.
      model_inflated_price_of_original_price (float): <p>The original price after tax of model (Only for taxable Shop).</p>
      model_inflated_price_of_promotion_price (float): <p>The discount price after tax of model (Only for taxable Shop).</p>
      model_local_price (float): <p>The local price of model calculated as:&nbsp;Local Price = CB Original Price × Local Adjustment Rate.<br />Reflects t
      model_local_promotion_price (float): <p>The local discount price of model calculated as: Local Discount Price = Local Price × Discount Rate.<br />Reflects th
      model_local_price_inflated (float): <p>The local price after tax of model (Only for taxable Shop).</p>
      model_local_promotion_price_inflated (float): <p>The local discount price after tax of model (Only for taxable Shop).</p>
    purchase_limit (int32): The max number of this product in the promotion price.
  start_time (timestamp): The time when discount activity start.
  discount_id (int64): Shopee's unique identifier for a discount activity.
  end_time (timestamp): The time when discount activity end.
  more (boolean): This is to indicate whether the item list is more than one page. If this value is true, you may want to continue to chec

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "da6b348a4a5e4162b885ecc73c85297f",
	"response": {
		"status": "ongoing",
		"discount_name": "test-upload-keep",
		"item_list": [
			{
				"item_id": 2800140208,
				"item_name": "hahahahahah",
				"normal_stock": 10,
				"item_promotion_stock": 12,
				"item_original_price": 11.1,
				"item_promotion_price": 1.92,
				"item_inflated_price_of_original_price": 12.1,
				"item_inflated_price_of_promotion_price": 12,
				"item_local_price": 9.99,
				"item_local_promotion_price": 1.72,
				"model_list": [
					{
						"model_id": 1755762,
						"model_name": "hahahahah",
						"model_normal_stock": 2,
						"model_promotion_stock": 10,
						"model_original_price": 1.9,
						"model_promotion_price": 1.86,
						"model_inflated_price_of_original_price": 2.2,
						"model_inflated_price_of_promotion_price": 2.1,
						"model_local_price": 1.71,
						"model_local_promotion_price": 1.67
					}
				],
				"purchase_limit": 1
			}
		],
		"start_time": 1604408400,
		"discount_id": 1000029882,
		"end_time": 1605276000,
		"more": false
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/discount/get_discount?access_token=access_token&discount_id=1000029882&page_no=1&page_size=50&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
