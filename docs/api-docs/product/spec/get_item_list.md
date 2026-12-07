# v2.product.get_item_list

method: GET  path: /api/v2/product/get_item_list

## Request Parameters

- offset (int64) REQUIRED
  sample: 0
  desc: Specifies the starting entry of data to return in the current call. Default is 0. if data is more than one page, the offset can be some entry to start
- page_size (int64) REQUIRED limits=[1,100]
  sample: 10
  desc: the size of one page.Max=100
- update_time_from (timestamp) REQUIRED
  sample: 1611311600
  desc: The update_time_from and update_time_to fields specify a date range for retrieving orders (based on the item update time). The update_time_from field 
- update_time_to (timestamp) REQUIRED
  sample: 1611311631
  desc: The update_time_from and update_time_to fields specify a date range for retrieving orders (based on the item update time). The update_time_to field is
- item_status (string[]) REQUIRED
  sample: ["NORMAL"]
  desc: <p>NORMAL/BANNED/UNLIST/<b><font color="#c24f4a">REVIEWING/SELLER_DELETE/SHOPEE_DELETE</font></b></p><p>If you want to search multiple status, please 

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Indicate waring details if hit waring. Empty if no waring happened.
request_id (string): The identifier for an API request for error tracking
response (object): 
  item (object[]): list of item info with item_id/ item_status/ update_time
    item_id (int64): Shopee's unique identifier for an item.
    item_status (string): <p>Enumerated type that defines the current status of the item. Applicable values: NORMAL,&nbsp;BANNED, UNLIST, <b><font
    update_time (timestamp): The update time of item.
    tag (object): 
      kit (boolean): <p>Indicate if the item is kit item.<br /></p>
  total_count (int64): total count of all items
  has_next_page (boolean): This is to indicate whether the item list is more than one page. If this value is true, you may want to continue to chec
  next_offset (int64): if has_next_page is true, this value need set to next request.offset

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "6faac36a4a3242aabad2941e3acd7297",
    "response": {
        "item": [
            {
                "item_id": 2500139861,
                "item_status": "NORMAL",
                "tag": {
                    "kit": false
                },
                "update_time": 1608128470
            }
        ],
        "total_count": 19,
        "has_next_page": true,
        "next_offset": 10
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/get_item_list?page_size=10&item_status=NORMAL&offset=0&partner_id=partner_id&access_token=access_token&timestamp=timestamp&update_time_from=1611311600&update_time_to=1611311631&sign=sign&shop_id=shop_id")
.asString();
```
