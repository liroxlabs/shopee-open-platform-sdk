# v2.payment.get_payout_detail

method: GET  path: /api/v2/payment/get_payout_detail

## Request Parameters

- page_size (int) REQUIRED
  sample: 10
  desc: Number of pages returned  max:100
- page_no (int) REQUIRED
  sample: 1
  desc: The page number  min:1  default:1
- payout_time_from (timestamp) REQUIRED
  sample: 1643365068
  desc: <p>Strat time. Maximum time range is 15 days</p>
- payout_time_to (timestamp) REQUIRED
  sample: 1659003469
  desc: End time

## Response Parameters

error (string): Error code
message (string): Error message
request_id (string): The unique id for request.
response (object): The business content of the response
  more (boolean): 
  payout_list (object[]): 
    payout_info (object): The information of payout.
      from_currency (string): The settlement currency of orders.
      payout_currency (string): The actual currency of payout.
      from_amount (float): The settlement amount.
      payout_amount (float): The actual amount of payout.
      exchange_rate (string): The exchange rate.
      payout_time (timestamp): The time of payout.
      pay_service (string): The service provider of seller. Available value: payoneer, pingpong, lianlian.
      payee_id (string): Seller's account to receive the payout.
    escrow_list (object[]): 
      escrow_amount (float): The total amount that the seller is expected to receive for the order.
      currency (string): The currency used for calculating escrow amount.
      order_sn (string): Shopee's unique identifier for an order.
    offline_adjustment_list (object[]): The list of offline adjustments.
      adjustment_amount (float): The amount of offline adjustments.
      module (string): The reason for offline adjustment.
      remark (string): The remark for the reason.
      scenario (string): The scenario of adjustment.
      adjustment_level (string): Dimension of offline adjustment. Available value: shop, order.
      order_sn (string): Shopee's unique identifier for an order.

## Response Sample

```json
{
    "request_id":"5bd2a33faed0007f4883797f590e2a26",
    "error":"",
    "message":"",
    "response":{
        "more":false,
        "payout_list":[
            {
                "payout_info":{
                    "from_currency":"VND",
                    "payout_currency":"USD",
                    "from_amount":591797912,
                    "payout_amount":25678.64,
                    "exchange_rate":"0.00",
                    "payout_time":1651842208,
                    "pay_service":"Payoneer",
                    "payee_id":"279016275538"
                },
                "escrow_list":[
                    {
                        "escrow_amount":20865,
                        "currency":"VND",
                        "order_sn":"220404NF3CFFNY"
                    },
                    {
                        "escrow_amount":53122,
                        "currency":"VND",
                        "order_sn":"220411AQSDPW3U"
                    },
                    {
                        "escrow_amount":41451,
                        "currency":"VND",
                        "order_sn":"2204108JRAHQ1B"
                    },
                    {
                        "escrow_amount":9018,
                        "currency":"VND",
                        "order_sn":"220404MGU5BKPQ"
                    }
                ],
                "offline_adjustment_list":[
                    {
                        "adjustment_amount":2,
                        "module":"Commission Fee",
                        "remark":"DRC commission fee adjustment",
                        "scenario":"Commission Fee Adjustment",
                        "adjustment_level":"shop",
                        "order_sn":"220322JUMMT0S0"
                    },
                    {
                        "adjustment_amount":8928,
                        "module":"Commission Fee",
                        "remark":"DRC commission fee adjustment",
                        "scenario":"Commission Fee Adjustment",
                        "adjustment_level":"shop",
                        "order_sn":"220310J24P8WCW"
                    },
                    {
                        "adjustment_amount":45,
                        "module":"Refund Amount",
                        "remark":"Order 220312Q2BN0SH1, New RR, compensate seller but system failed to refund seller. Refund seller according to email Re: [VN] New R/R flow - Offline Compensation for Mall CB Sellers",
                        "scenario":"Refund Compensation",
                        "adjustment_level":"shop",
                        "order_sn":"220312Q2BN0SH1"
                    },
                    {
                        "adjustment_amount":1572,
                        "module":"Commission Fee",
                        "remark":"DRC commission fee adjustment",
                        "scenario":"Commission Fee Adjustment",
                        "adjustment_level":"shop",
                        "order_sn":"220313SMG81WP8"
                    }
                ]
            }
        ]
    }
}


```

## Request Sample (Java)

```java
{
    "payout_time_from": "1651680000",
    "payout_time_to": "1651939200",
    "page_size": 5,
    "page_no": 1
}
```
