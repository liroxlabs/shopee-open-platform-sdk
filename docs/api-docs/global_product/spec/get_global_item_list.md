# v2.global_product.get_global_item_list

method: GET  path: /api/v2/global_product/get_global_item_list

## Request Parameters

- offset (string) REQUIRED
  sample: AAAAFA==
  desc: Specifies the starting entry of data to return in the current call. Default is null. if data is more than one page, the offset can be some entry to st
- page_size (int) REQUIRED
  sample: 10
  desc: The size of one page. Limit is [1,50].
- update_time_from (timestamp) REQUIRED
  sample: 1611311600
  desc: The update_time_from and update_time_to fields specify a date range for retrieving orders (based on the item update time). The update_time_from field 
- update_time_to (timestamp) REQUIRED
  sample: 1611311631
  desc: The update_time_from and update_time_to fields specify a date range for retrieving orders (based on the item update time). The update_time_to field is

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning massage.
request_id (string): The identifier of the API request for error tracking.
response (object): 
  global_item_list (object[]): 
    global_item_id (int): Shopee's unique identifier for an global item.
    update_time (timestamp): Timestamp that indicates the last time that there was a change in value of the item, such as price/stock change.
  total_count (int): Total global item count.
  has_next_page (boolean): This is to indicate whether the item list is more than one page. If this value is true, you may want to continue to chec
  offset (string): If has_next_page is true, this value need set to next request.offset.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "79121bb8ce90449e81743a15067410f3",
    "response": {
        "global_item_list": [
            {
                "global_item_id": 2300146833,
                "update_time": 1608967817
            },
            {
                "global_item_id": 2300146832,
                "update_time": 1608967814
            },
            {
                "global_item_id": 2300146831,
                "update_time": 1608967813
            },
            {
                "global_item_id": 2300146830,
                "update_time": 1608967809
            },
            {
                "global_item_id": 2300146829,
                "update_time": 1608967809
            },
            {
                "global_item_id": 2300146828,
                "update_time": 1608967805
            },
            {
                "global_item_id": 2300146827,
                "update_time": 1608967802
            },
            {
                "global_item_id": 2300146826,
                "update_time": 1608967802
            },
            {
                "global_item_id": 2300146825,
                "update_time": 1608967801
            },
            {
                "global_item_id": 2300146824,
                "update_time": 1608967800
            }
        ],
        "total_count": 826,
        "has_next_page": true,
        "offset": "AAAAFA=="
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/global_product/get_global_item_list?partner_id=partner_id&update_time_from=1611311600&update_time_to=1611311631&merchant_id=merchant_id&page_size=10&access_token=access_token&timestamp=timestamp&sign=sign&offset=AAAAFA==")
.asString();
```
