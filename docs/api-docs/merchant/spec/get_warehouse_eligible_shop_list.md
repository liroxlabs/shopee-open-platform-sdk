# v2.merchant.get_warehouse_eligible_shop_list

method: POST  path: /api/v2/merchant/get_warehouse_eligible_shop_list

## Request Parameters

- warehouse_id (int) REQUIRED
  desc: <p>Warehouse address identifier.<br /></p>
- warehouse_type (int) REQUIRED
  desc: <p>1 means pickup warehouse</p><p>2 means return warehouse<br /></p>
- cursor (object) REQUIRED
  desc: <p>// how to use DoubleSidedCursor</p><p>// Get data for the first page: Please pass next_id = 0 or nil, page_size = {your page size}.</p><p>// Get da
    - next_id (int) REQUIRED
    - prev_id (int) REQUIRED
    - page_size (int) REQUIRED
      desc: <p>The size of one page. Limit is [1,30].<br /></p>

## Response Parameters

request_id (string): <p>The identifier of the API request for error tracking.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
response (object): 
  shop_list (object[]): <p>Eligible shop list of the warehouse</p>
    shop_id (int): <p>Shopee's unique identifier for a shop.<br /></p>
    shop_name (string): <p>Name of the shop.<br /></p>
  cursor (object): 
    next_id (int): 
    prev_id (int): 
    page_size (int): 

## Response Sample

```json
{
    "error": null,
    "message": null,
    "request_id": "94bec7620823b3e78ed50fa6c8ec8381",
    "response": {
        "cursor": {
            "next_id": 222859324,
            "page_size": 4,
            "prev_id": null
        },
        "shop_list": [
            {
                "shop_id": 222859294,
                "shop_name": "test_shop11"
            },
            {
                "shop_id": 222859295,
                "shop_name": "test_shop12"
            },
            {
                "shop_id": 222859296,
                "shop_name": "test_shop13"
            },
            {
                "shop_id": 222859324,
                "shop_name": "test_shop14"
            }
        ]
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://open.admin.shopee.io/api/v2/merchant/list_shop_by_warehouse?access_token=access_token&merchant_id=merchant_id&partner_id=partner_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"cursor\": {},
   \"warehouse_id\": 100,
   \"warehouse_type\": 1
}")
.asString();
```
