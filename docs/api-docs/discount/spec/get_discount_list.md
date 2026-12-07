# v2.discount.get_discount_list

method: GET  path: /api/v2/discount/get_discount_list

## Request Parameters

- discount_status (string) REQUIRED
  sample: ongoing
  desc: The status filter for retriveing discount list. Available value: upcoming/ongoing/expired/all.
- page_no (int) REQUIRED
  sample: 1
  desc: <p>Specifies the page number of data to return in the current call. Starting from 1. if data is more than one page, the page_no can be some entry to s
- page_size (int) REQUIRED
  sample: 100
  desc: If many items are available to retrieve, you may need to call GetDiscountsList multiple times to retrieve all the data. Each result set is returned as
- update_time_from (timestamp) REQUIRED
  sample: 1643860467
  desc: The update_time_from and update_time_to fields specify a date range for retrieving orders (based on the discount update time). The maximum date range 
- update_time_to (timestamp) REQUIRED
  sample: 1646020467
  desc: The update_time_from and update_time_to fields specify a date range for retrieving orders (based on the discount update time). The maximum date range 

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier of the API request for error tracking.
response (object): Detail informations you are querying.
  discount_list (object[]): The discounts created in this shop.
    status (string): The status of discount.
    discount_name (string): Title of the discount.
    start_time (timestamp): The time when discount activity start.
    end_time (timestamp): The time when discount activity end.
    discount_id (int): Shopee's unique identifier for a discount activity.
    source (int): Source of the discount. 7: live stream, 1: admin, 0: others
  more (boolean): <p>This is to indicate whether the item list is more than one page. If this value is true, you may want to continue to c

## Response Sample

```json
{
    "message": "",
    "request_id": "2e922c7e07fd8c9f6c8481b3b8d3d2fe",
    "response": {
        "discount_list": [
            {
                "status": "ongoing",
                "discount_name": "testqwert001",
                "start_time": 1644910200,
                "discount_id": 1000021581,
                "source": 0,
                "end_time": 1645864200
            },
            {
                "status": "ongoing",
                "discount_name": "testqwerty002",
                "start_time": 1644910200,
                "discount_id": 1000021582,
                "source": 0,
                "end_time": 1646037000
            },
            {
                "status": "ongoing",
                "discount_name": "testasdfgxcvyt003",
                "start_time": 1644909420,
                "discount_id": 1000021583,
                "source": 0,
                "end_time": 1645173000
            }
        ],
        "more": false
    },
    "error": ""
}
```

## Request Sample (Java)

```java
{
    "discount_status": "ongoing",
    "page_no": 1,
    "page_size": 100
}
```
