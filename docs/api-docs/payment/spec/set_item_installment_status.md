# v2.payment.set_item_installment_status

method: POST  path: /api/v2/payment/set_item_installment_status

## Request Parameters

- item_id_list (int[]) REQUIRED
  desc: The id array of the item, Max :100
- tenure_list (int[]) REQUIRED
  desc: <p>Staged array, TH must be [3,6,10], TW region tenures must be in [3,6,12,24], [] means closed</p>
- participate_plan_ahora (boolean) REQUIRED
  desc: Only applicable and required for local AR sellers.

## Response Parameters

error (string): Error code
message (string): Error message
request_id (string): Request id
response (object): The business content of the response
  item_installment_list (object[]): 
    item_id (int): Item unique id
    tenure_list (int[]): The tenures of item support installment. [] represents with no installment
  item_plan_ahora_list (object[]): Only applicable for local AR sellers.
    item_id (int): Only applicable for local AR sellers.
    participate_plan_ahor (boolean): Only applicable for local AR sellers.

## Response Sample

```json
1.All success(Error&message is empty)
{
    "response": {
        "item_installment_list": [{
            "item_id": 1,
            "tenure_list": [3, 6, 9]
        }]
    },
    "error": "",
    "message": "",
    "request_id": "xduiwekui134"
}

2. Partial success (error&message is empty and returns the reason why the item failed)
{
    "response": {
        "item_installment_list": [{
                "item_id": 1,
                "tenure_list": [3, 6, 9]
            },
            {
                "item_id": 2,
                "fail_error": "xxxx",
                "fail_message": "xxxxx"
            }
        ]
    },
    "error": "",
    "message": "",
    "request_id": "xduiwekui134"
}
3.All fail (error&message is not empty and shows)
{
    "response": {
        "item_installment_list": []
    },
    "error": "xxxxx",
    "message": "xxxxx",
    "request_id": "xduiwekui134"
}
```
