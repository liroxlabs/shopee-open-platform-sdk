# v2.payment.get_shop_installment_status

method: GET  path: /api/v2/payment/get_shop_installment_status

## Request Parameters


## Response Parameters

error (string): Error code
message (string): Error message
request_id (string): Request Id
response (object): The business content of the response.
  installment_status (int): <p>The installment status for the shop</p>

## Response Sample

```json
 {
    "response": {
        "installment_status": 0
    },
    "error": "",
    "message": "",
    "request_id": "xduiwekui134"
}
```
