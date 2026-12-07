# v2.payment.get_escrow_list

method: GET  path: /api/v2/payment/get_escrow_list

## Request Parameters

- release_time_from (timestamp) REQUIRED
  sample: 1651680000
  desc: Query start time
- release_time_to (timestamp) REQUIRED
  sample: 1651939200
  desc: Query end time
- page_size (int32) REQUIRED
  sample: 40
  desc: Number of pages returned  max:100  default:40
- page_no (int32) REQUIRED
  sample: 1
  desc: The page number  min:1  default:1

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): The business content of the response
  escrow_list (object[]): <p>The list of escrow order sn.</p>
    order_sn (string): <p>Shopee's unique identifier for an order.</p>
    payout_amount (float): The settlement amount
    escrow_release_time (timestamp): The release time
  more (boolean): <p>This is to indicate whether the escrow list is more than one page. If this value is true, you may want to continue to

## Response Sample

```json
{
    "request_id": "8d7de8c04b4cd5f3df9e4aa98c2d87d1",
    "error": "",
    "message": "",
    "response": {
        "more": true,
        "escrow_list": [
            {
                "order_sn": "220415N6SB140P",
                "payout_amount": 57334,
                "escrow_release_time": 1651849648
            },
            {
                "order_sn": "220415M9J6GHBP",
                "payout_amount": 5930,
                "escrow_release_time": 1651849648
            },
            {
                "order_sn": "220415K6R91FDM",
                "payout_amount": 5241,
                "escrow_release_time": 1651849648
            },
            {
                "order_sn": "220415MHVS4FC5",
                "payout_amount": 21221,
                "escrow_release_time": 1651849648
            },
            {
                "order_sn": "220415MD350XCE",
                "payout_amount": 12028,
                "escrow_release_time": 1651849648
            }
        ]
    }
}
```

## Request Sample (Java)

```java
{
    "release_time_from": "1651680000",
    "release_time_to": "1651939200",
    "page_size": 40,
    "page_no": 1
}
```
