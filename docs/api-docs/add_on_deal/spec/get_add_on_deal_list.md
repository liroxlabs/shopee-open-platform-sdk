# v2.add_on_deal.get_add_on_deal_list

method: GET  path: /api/v2/add_on_deal/get_add_on_deal_list

## Request Parameters

- promotion_status (string) REQUIRED limits=[all,upcoming,ongoing,expired]
  sample: all
  desc: The Status of add on deal，default status is all
- page_no (int) REQUIRED limits=[1,1000]
  sample: 1
  desc: The default page number is 1
- page_size (int) REQUIRED limits=[1,100]
  sample: 100
  desc: The default page size is 100

## Response Parameters

error (string): Error code
message (string): The description of error code
request_id (string): The identifier of the API request for error tracking
response (object): 
  add_on_deal_list (object[]): The list of add on deal id
    start_time (int): The time when add on deal activity start.
    end_time (int): The time when add on deal activity end
    promotion_type (int): The type of add on deal：add on discount =0；gift with mini spend=1
    purchase_min_spend (float): The minimum purchase amount that needs to be met to buy the gift with min.Spend
    add_on_deal_id (int): Shopee's unique identifier for an add on deal activity.
    per_gift_num (int): Number of gifts that buyers can get
    promotion_purchase_limit (int): Max. number of add-on products that a customer can purchase per order.
    add_on_deal_name (string): Title of the add on deal
    source (int): The create source of bundle deal：Seller=1，shopee admin=0
    sub_item_prioriry (int[]): The display sequence of sub item in buyer side
  more (boolean): This is to indicate whether the promotion list is more than one page. If this value is true, you may want to continue to

## Response Sample

```json
{
    "message": "",
    "request_id": "dc46d78810be446693995d31d03312c0",
    "response": {
        "add_on_deal_list": [
            {
                "start_time": 1617105600,
                "purchase_min_spend": "3.0",
                "promotion_type": 0,
                "source": 1,
                "add_on_deal_id": 20183,
                "end_time": 1617195600,
                "add_on_deal_name": "Bundle deal name test",
                "per_gift_num": 1,
                "promotion_purchase_limit": 12,
                "sub_item_priority":[]
            }
        ],
        "more": true
    },
    "error": ""
}
```

## Request Sample (Java)

```java
{
    "promotion_status": "all",
    "page_no": 1,
    "page_size": 100
}
```
