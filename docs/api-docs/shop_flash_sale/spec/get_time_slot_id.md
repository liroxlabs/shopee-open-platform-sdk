# v2.shop_flash_sale.get_time_slot_id

method: GET  path: /api/v2/shop_flash_sale/get_time_slot_id

## Request Parameters

- start_time (timestamp) REQUIRED
  sample: 1721978628
  desc: <pre><span style="font-family:Roboto, &quot;Helvetica Neue&quot;, Helvetica, &quot;Droid Sans&quot;, Arial, sans-serif;">min = now, max=2145887999, sh
- end_time (timestamp) REQUIRED
  sample: 1727335428
  desc: <pre><span style="font-family:Roboto, &quot;Helvetica Neue&quot;, Helvetica, &quot;Droid Sans&quot;, Arial, sans-serif;">should be &gt; start_time, ma

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.</p>
error (string): <p>Indicate error type if hit error. Empty if no error happened<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
response (object[]): 
  timeslot_id (int64): 
  start_time (timestamp): <p>the start time of time slot</p>
  end_time (timestamp): <p>the end time of time slot<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "714ef30d3afbbc83c14386b6e9644341",
    "response": [
        {
            "end_time": 1723654799,
            "start_time": 1723651200,
            "timeslot_id": 236767490043904
        },
        {
            "end_time": 1723741199,
            "start_time": 1723737600,
            "timeslot_id": 238023522603008
        },
        {
            "end_time": 1723784399,
            "start_time": 1723780800,
            "timeslot_id": 238528592310272
        },
        {
            "end_time": 1723823999,
            "start_time": 1723820400,
            "timeslot_id": 238024130777088
        },
        {
            "end_time": 1723913999,
            "start_time": 1723910400,
            "timeslot_id": 238580874309632
        }
    ]
}
```
