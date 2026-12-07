# v2.shop_flash_sale.get_shop_flash_sale

method: GET  path: /api/v2/shop_flash_sale/get_shop_flash_sale

## Request Parameters

- flash_sale_id (int64) REQUIRED

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.</p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
response (object): 
  timeslot_id (int64): 
  flash_sale_id (int64): 
  status (int32): <p>the status of shop flash sale</p><p>0: deleted</p><p>1: enabled</p><p>2: disabled</p>
  start_time (timestamp): <p>the start time of shop flash sale</p>
  end_time (timestamp): <p>the end time of shop flash sale<br /></p>
  enabled_item_count (int32): <p>the number of enabled items in shop flash sale</p>
  item_count (int32): <p>the number of items in shop flash sale<br /></p>
  type (int32): <p>the state of shop flash sale</p><p>1: upcoming</p><p>2: ongoing</p><p>3: expired</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "4f0c979980b49d02f352fdc81dace741",
    "response": {
        "enabled_item_count": 0,
        "end_time": 1725040799,
        "flash_sale_id": 802063533822541,
        "item_count": 0,
        "start_time": 1725033600,
        "status": 3,
        "timeslot_id": 237859372232704,
        "type": 1
    }
}
```
