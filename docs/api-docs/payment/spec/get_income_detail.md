# v2.payment.get_income_detail

method: GET  path: /api/v2/payment/get_income_detail

## Request Parameters

- date_from (string) REQUIRED
  sample: 2025-09-25
  desc: <p>Start date (YYYY-MM-DD) of the income reference period. This field is only used for Income Status = Released, the other statuses will display all r
- date_to (string) REQUIRED
  sample: 2025-09-30
  desc: <p>End date (YYYY-MM-DD) of the income reference period. Must be later than date_from. This field is only used for Income Status = Released, the other
- income_status (int32) REQUIRED
  sample: 1
  desc: <p>Status of Seller Income payout (Enum - Desc)</p><p><br /></p><p>Local</p><p>1 -Released</p><p>2 - Pending</p><p>CB</p><p>0 - To Release</p><p>1 -&n
- cursor (string) REQUIRED
  sample: 176714986216530
  desc: <p>Pagination token for the next set of results. Use an empty string "" for the first request.</p>
- page_size (int64) REQUIRED
  sample: 30
  desc: <p>Number of income detail records to retrieve per page</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p><p>&lt;path&gt;&lt;/path&gt;&lt;path&gt;&lt;/path&gt;<
income_detail_list (object): <p>List of income detail records returned for the specified time range and status.</p>
  next_page (object): <p>Contains pagination metadata for fetching the next page.</p>
    cursor (string): <p>Token to retrieve the next page of results. Returns empty if there is no more data.</p>
    page_size (int32): <p>Number of records returned per page.</p>
  income_detail_list_item (object): <p>List of income detail objects</p>
    payment_method (string): <p>Payment channel or method used for the order</p>
    order_sn (string): <p>Unique order serial number associated with the income record.</p>
    description (string): <p>Type of income or billing item — e.g., Order Income, Adjustment etc</p>
    status (string): <p>Status description of the order income or payout.</p>
    currency (string): <p>Currency in which the income was transacted.</p>
    estimated_escrow_amount (float): <p>Estimated escrow amount pending release for the order.</p>
    estimated_payout_time (int64): <p>Estimated payout time (Unix timestamp). Applicable for Pending/To Release status.</p>
    to_release_amount (float): <p>Amount that is queued for release to seller (Cross Border only).</p>
    creation_date (int64): <p>Order creation timestamp (Unix format).</p>
    released_amount (float): <p>Amount successfully released to the seller.</p>
    actual_payout_time (int64): <p>Actual payout time (Unix timestamp) when funds were transferred.</p>

## Response Sample

```json
{
    "error": "",
    "income_detail_list": {
        "list": [
            {
                "actual_payout_time": 1762532978,
                "currency": "IDR",
                "order_sn": "251101MPY3RDD3",
                "payment_method": "Cash on Delivery",
                "released_amount": 19246,
                "status": "Dana telah dilepaskan"
            },
            {
                "actual_payout_time": 1762532566,
                "currency": "IDR",
                "order_sn": "251102PVD4RMNF",
                "payment_method": "Cash on Delivery",
                "released_amount": 19125,
                "status": "Dana telah dilepaskan"
            },
            {
                "actual_payout_time": 1762530072,
                "currency": "IDR",
                "order_sn": "251101KV5GUESA",
                "payment_method": "ShopeePay Balance",
                "released_amount": 21455,
                "status": "Dana telah dilepaskan"
            },
            {
                "actual_payout_time": 1762529568,
                "currency": "IDR",
                "order_sn": "251101MMCCDJ3N",
                "payment_method": "Cash on Delivery",
                "released_amount": 19246,
                "status": "Dana telah dilepaskan"
            },
            {
                "actual_payout_time": 1762529117,
                "currency": "IDR",
                "order_sn": "251103RVWNM3HC",
                "payment_method": "Cash on Delivery",
                "released_amount": 39743,
                "status": "Dana telah dilepaskan"
            },
            {
                "actual_payout_time": 1762528957,
                "currency": "IDR",
                "order_sn": "251103RBJT4SNQ",
                "payment_method": "Cash on Delivery",
                "released_amount": 31619,
                "status": "Dana telah dilepaskan"
            },
            {
                "actual_payout_time": 1762528198,
                "currency": "IDR",
                "order_sn": "251028ABKCKESK",
                "payment_method": "Cash on Delivery",
                "released_amount": 40993,
                "status": "Dana telah dilepaskan"
            },
            {
                "actual_payout_time": 1762527039,
                "currency": "IDR",
                "order_sn": "2510251MRCQ5NM",
                "payment_method": "Cash on Delivery",
                "released_amount": 21472,
                "status": "Dana telah dilepaskan"
            },
            {
                "actual_payout_time": 1762526637,
                "currency": "IDR",
                "order_sn": "251103SE7GQU1Y",
                "payment_method": "Online Payment",
                "released_amount": 224214,
                "status": "Dana telah dilepaskan"
            },
            {
                "actual_payout_time": 1762524417,
                "currency": "IDR",
                "order_sn": "251102PTG2QQNT",
                "payment_method": "Cash on Delivery",
                "released_amount": 19246,
                "status": "Dana telah dilepaskan"
            }
        ],
        "next_page": {
            "cursor": "216223606250140",
            "page_size": 10
        }
    },
    "message": "",
    "request_id": "956651be4362b78fb565545dcc83a400"
}
```

## Request Sample (Java)

```java
{
    "shop_id": 406906,
    "income_status": 1,
    "date_from": "2025-08-08",
    "date_to": "2025-08-20",
    "cursor": "",
    "limit": 5
    }
}
```
