# v2.product.get_item_promotion

method: GET  path: /api/v2/product/get_item_promotion

## Request Parameters

- item_id_list (int64[]) REQUIRED
  sample: 13233406680,17924576533
  desc: Item ID list, can send 1 to 50 items.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Waring message.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  success_list (object[]): Success item promotion info.
    item_id (int): The identity of product item.
    promotion (object[]): Item promotion info list
      promotion_type (string): Promotion type, Applicable values: See Data Definition- PromotionType.
      promotion_id (uint64): The identity of item promotion.
      model_id (int64): The identity of product model.
      start_time (timestamp): Promotion start tiem.
      end_time (timestamp): Promotion end item.
      promotion_price_info (object[]): Promotion price info.
        promotion_price (float): Promotion price.
      promotion_staging (string): Could be ongoing/upcoming
      promotion_stock_info_v2 (object): <p>new promotion stock<br /></p>
        summary_info (object): <p>stock summary info<br /></p>
        total_reserved_stock (int32): <p>Total Stock reserved for promotion<br /></p>
  failure_list (object[]): Fail item promotion info.
    item_id (int64): The identity of item.
    failed_reason (string): Fail reason.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "c878e05df6313b180d40ba67cac74caf",
    "response": {
        "success_list": [
            {
                "item_id": 800188562,
                "promotion": [
                    {
                        "promotion_type": "Discount Promotions",
                        "promotion_id": 649305216139969,
                        "model_id": 9184960,
                        "start_time": 1650609000,
                        "end_time": 1650616200,
                        "promotion_price_info": [
                            {
                                "promotion_price": 160
                            }
                        ],
                        "promotion_staging": "upcoming",
                        "promotion_stock_info_v2": {
                            "summary_info": {
                                "total_reserved_stock": 0
                            }
                        }
                    },
                    {
                        "promotion_type": "Discount Promotions",
                        "promotion_id": 649305216139969,
                        "model_id": 9182545,
                        "start_time": 1650609000,
                        "end_time": 1650616200,
                        "promotion_price_info": [
                            {
                                "promotion_price": 160
                            }
                        ],
                        "promotion_staging": "upcoming",
                        "promotion_stock_info_v2": {
                            "summary_info": {
                                "total_reserved_stock": 20
                            }
                        }
                    },
                    {
                        "promotion_type": "Discount Promotions",
                        "promotion_id": 649305216139969,
                        "model_id": 9182546,
                        "start_time": 1650609000,
                        "end_time": 1650616200,
                        "promotion_price_info": [
                            {
                                "promotion_price": 160
                            }
                        ],
                        "promotion_staging": "upcoming",
                        "promotion_stock_info_v2": {
                            "summary_info": {
                                "total_reserved_stock": 20
                            }
                        }
                    }
                ]
            }
        ]
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/get_item_promotion?access_token=access_token&item_id_list= 13233406680,17924576533&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
