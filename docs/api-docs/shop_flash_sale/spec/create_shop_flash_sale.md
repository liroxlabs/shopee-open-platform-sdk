# v2.shop_flash_sale.create_shop_flash_sale

method: POST  path: /api/v2/shop_flash_sale/create_shop_flash_sale

## Request Parameters

- timeslot_id (int64) REQUIRED
  desc: <p>can get it from v2.shop_flash_sale.get_time_slot_id API, and you can only use the timeslot which start_time &gt; now</p>

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
response (object): 
  timeslot_id (int64): 
  flash_sale_id (int64): 
  status (int32): <p>the status of shop flash sale</p><p>0: deleted</p><p>1: enabled</p><p>2: disabled</p><p>3: system_rejected</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "c3bc89a8034304e76215d1493ff6c441",
    "response": {
        "flash_sale_id": 802078102721101,
        "status": 1,
        "timeslot_id": 236767490043904
    }
}
```
