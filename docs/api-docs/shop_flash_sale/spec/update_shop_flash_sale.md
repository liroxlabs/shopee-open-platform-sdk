# v2.shop_flash_sale.update_shop_flash_sale

method: POST  path: /api/v2/shop_flash_sale/update_shop_flash_sale

## Request Parameters

- flash_sale_id (int64) REQUIRED
- status (int32) REQUIRED
  sample: 1
  desc: <p>the status of shop flash sale you want to set, you cannot edit the shop flash sale in 'system_rejected' status</p><p><br /></p><p>Disabling this Fl

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
response (object): 
  timeslot_id (int64): 
  flash_sale_id (int64): 
  status (int32): <p>the status of shop flash sale</p><p>0: deleted</p><p>1: enabled</p><p>2: disabled</p><p>3: system_rejected, you canno

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "f9faf3080ea7ce95014f3aaab700e141",
    "response": {
        "flash_sale_id": 802053471670861,
        "status": 2,
        "timeslot_id": 236758518403072
    }
}
```
