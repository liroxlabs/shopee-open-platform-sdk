# v2.payment.get_payout_info

method: GET  path: /api/v2/payment/get_payout_info

## Request Parameters

- payout_time_from (timestamp) REQUIRED
  sample: 1643365068
  desc: <p>Start time. Maximum time range is 15 days<br /></p>
- payout_time_to (timestamp) REQUIRED
  sample: 1659003469
  desc: <p>Payout End time<br /></p>
- page_size (int) REQUIRED
  sample: 10
  desc: <p>Number of pages returned max:100<br /></p>
- cursor (string) REQUIRED
  sample: ""
  desc: <p>Specifies the starting entry of data to return in the current call. Default is "". If data is more than one page, the offset can be some entry to s

## Response Parameters

message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  payout_list (object): 
    from_currency (string): <p>The settlement currency of orders.<br /></p>
    payout_currency (string): <p>The actual currency of payout.<br /></p>
    from_amount (float): <p>The settlement amount.<br /></p>
    payout_amount (float): <p>The actual amount of payout.<br /></p>
    exchange_rate (string): <p>The exchange rate.<br /></p>
    payout_time (timestamp): <p>The time of payout.<br /></p>
    pay_service (string): <p>The service provider of seller. Available value: payoneer, pingpong, lianlian.<br /></p>
    payee_id (string): <p>Seller's account to receive the payout.<br /></p>
    encrypted_payout_id (string): <p>payout id used to query API "v2.get_billing_item_info" as request parameters. User can get detailed billing items und
  more (boolean): <p>True or False<br /></p>
  next_cursor (string): <p>used for next batch data query. will return empty when all data been returned<br /></p>

## Response Sample

```json
{
    "response": {
        "payout_list": [
            {
                "from_currency": "SGD",
                "payout_currency": "SGD",
                "from_amount": 1,
                "payout_amount": 1,
                "exchange_rate": "1",
                "payout_time": 1691638015,
                "pay_service": "",
                "payee_id": "",
                "encrypted_payout_id": "11796795500890875355"
            },
            {
                "from_currency": "SGD",
                "payout_currency": "SGD",
                "from_amount": -594.78,
                "payout_amount": -594.78,
                "exchange_rate": "1",
                "payout_time": 1691637692,
                "pay_service": "",
                "payee_id": "",
                "encrypted_payout_id": "1037637926329180766"
            },
            {
                "from_currency": "SGD",
                "payout_currency": "SGD",
                "from_amount": 594.78,
                "payout_amount": 594.78,
                "exchange_rate": "1",
                "payout_time": 1691637245,
                "pay_service": "",
                "payee_id": "",
                "encrypted_payout_id": "17595368892219955875"
            },
            {
                "from_currency": "SGD",
                "payout_currency": "SGD",
                "from_amount": -1769.01,
                "payout_amount": -1769.01,
                "exchange_rate": "1",
                "payout_time": 1691050374,
                "pay_service": "",
                "payee_id": "",
                "encrypted_payout_id": "16061973102097436445"
            }
        ],
        "more": false,
        "next_cursor": ""
    },
    "error": "",
    "message": "",
    "request_id": "bdb077c90923be4527a374c1e6db2400"
}
```

## Request Sample (Java)

```java
{
    "shop_id": 1002640038,
    "payout_time_from": 1690848000,
    "payout_time_to": 1691971200,
    "page_size": 10,
    "cursor":""
}
```
