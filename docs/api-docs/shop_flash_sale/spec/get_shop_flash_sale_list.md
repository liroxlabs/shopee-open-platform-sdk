# v2.shop_flash_sale.get_shop_flash_sale_list

method: GET  path: /api/v2/shop_flash_sale/get_shop_flash_sale_list

## Request Parameters

- type (int32) REQUIRED
  sample: 1
  desc: <p>you can use this filed to search different state of shop flash sale</p><p><br /></p><p>0: all state</p><p>1: upcoming state</p><p>2: ongoing state<
- start_time (timestamp) REQUIRED
  sample: 1721978628
  desc: <p>you should use start_time and end_time together, and start_time shoule be &lt;&nbsp;end_time</p>
- end_time (timestamp) REQUIRED
  sample: 1727335428
  desc: <p>you should use start_time and end_time together, and start_time shoule be &lt;&nbsp;end_time<br /></p>
- offset (int64) REQUIRED
  sample: 0
  desc: <pre>min=0,max=1000</pre>
- limit (int64) REQUIRED
  sample: 10
  desc: <pre>min=1,max=100</pre>

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
response (object): 
  total_count (int64): <p>the number of shop flash sale that the shop has</p>
flash_sale_list (object[]): 
  timeslot_id (int64): 
  flash_sale_id (int64): 
  status (int32): <p>the status of shop flash sale</p><p>0: deleted</p><p>1: enabled</p><p>2: disabled</p><p>3: system_rejected, you canno
  start_time (timestamp): <p>the start time of shop flash sale<br /></p>
  end_time (timestamp): <p>the end time of shop flash sale<br /></p>
  enabled_item_count (int32): <p>the number of enabled items in shop flash sale</p>
  item_count (int32): <p>the number of items in shop flash sale<br /></p>
  type (int32): <p>the state of shop flash sale</p><p>1: upcoming</p><p>2: ongoing</p><p>3: expired</p>
  remindme_count (int64): <p>No. of Reminders Set<br /></p>
  click_count (int64): <p>No. of Product Clicks<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "ea1b97881ec32a4917c31ef67e334841",
    "response": {
        "flash_sale_list": [
            {
                "click_count": 0,
                "enabled_item_count": 0,
                "end_time": 1725040799,
                "flash_sale_id": 802063533822541,
                "item_count": 0,
                "remindme_count": 0,
                "start_time": 1725033600,
                "status": 3,
                "timeslot_id": 237859372232704,
                "type": 1
            },
            {
                "click_count": 0,
                "enabled_item_count": 0,
                "end_time": 1725040799,
                "flash_sale_id": 802063460422221,
                "item_count": 0,
                "remindme_count": 0,
                "start_time": 1725033600,
                "status": 1,
                "timeslot_id": 237859372232704,
                "type": 1
            },
            {
                "click_count": 0,
                "enabled_item_count": 0,
                "end_time": 1725040799,
                "flash_sale_id": 802063428973133,
                "item_count": 0,
                "remindme_count": 0,
                "start_time": 1725033600,
                "status": 1,
                "timeslot_id": 237859372232704,
                "type": 1
            },
            {
                "click_count": 0,
                "enabled_item_count": 0,
                "end_time": 1725040799,
                "flash_sale_id": 802063403799117,
                "item_count": 0,
                "remindme_count": 0,
                "start_time": 1725033600,
                "status": 1,
                "timeslot_id": 237859372232704,
                "type": 1
            },
            {
                "click_count": 0,
                "enabled_item_count": 0,
                "end_time": 1725040799,
                "flash_sale_id": 802056428671565,
                "item_count": 0,
                "remindme_count": 0,
                "start_time": 1725033600,
                "status": 1,
                "timeslot_id": 237859372232704,
                "type": 1
            },
            {
                "click_count": 0,
                "enabled_item_count": 0,
                "end_time": 1723737599,
                "flash_sale_id": 802053532512845,
                "item_count": 0,
                "remindme_count": 0,
                "start_time": 1723734000,
                "status": 1,
                "timeslot_id": 236768131772416,
                "type": 1
            },
            {
                "click_count": 0,
                "enabled_item_count": 0,
                "end_time": 1723694399,
                "flash_sale_id": 802053471670861,
                "item_count": 0,
                "remindme_count": 0,
                "start_time": 1723690800,
                "status": 2,
                "timeslot_id": 236758518403072,
                "type": 1
            },
            {
                "click_count": 0,
                "enabled_item_count": 2,
                "end_time": 1723859999,
                "flash_sale_id": 802024002515533,
                "item_count": 3,
                "remindme_count": 0,
                "start_time": 1723856400,
                "status": 2,
                "timeslot_id": 218099200790528,
                "type": 1
            },
            {
                "click_count": 0,
                "enabled_item_count": 0,
                "end_time": 1722275999,
                "flash_sale_id": 798811027231309,
                "item_count": 0,
                "remindme_count": 0,
                "start_time": 1722272400,
                "status": 1,
                "timeslot_id": 230377048469504,
                "type": 3
            },
            {
                "click_count": 0,
                "enabled_item_count": 0,
                "end_time": 1722272399,
                "flash_sale_id": 798802932232781,
                "item_count": 0,
                "remindme_count": 0,
                "start_time": 1722268800,
                "status": 1,
                "timeslot_id": 230205119754240,
                "type": 3
            }
        ],
        "total_count": 107
    }
}
```
