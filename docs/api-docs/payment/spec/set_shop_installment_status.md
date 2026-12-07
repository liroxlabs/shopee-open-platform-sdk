# v2.payment.set_shop_installment_status

method: POST  path: /api/v2/payment/set_shop_installment_status

## Request Parameters

- installment_status (int) REQUIRED
  sample: 0
  desc: <p>The status of installment contains 1 and 0.</p>

## Response Parameters

request_id (string): 
error (string): 
message (string): 
response (object): 
  installment_status (int): 

## Response Sample

```json
{
"response": {
"installment_status": 0
},
"error": "",
"message": "",
"request_id": "c164225d3568c9023dc42822ffe6ff6a"
}
```
