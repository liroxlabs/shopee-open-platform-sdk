# v2.shop_flash_sale.delete_shop_flash_sale

method: POST  path: /api/v2/shop_flash_sale/delete_shop_flash_sale

## Request Parameters

- flash_sale_id (int64) REQUIRED
  desc: <p>cannot delete ongoing and expired shop flash sale</p>

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
response (object): 
  timeslot_id (int64): 
  flash_sale_id (int64): 
  status (int32): <p>the status of shop flash sale</p><p>0: deleted</p><p>1: enabled</p><p>2: disabled</p><p>3: system_rejected</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "60693a3da7b2c1ec1ffe4259af485941",
    "response": {
        "flash_sale_id": 802053515727437,
        "status": 0,
        "timeslot_id": 236758518403072
    }
}
```
