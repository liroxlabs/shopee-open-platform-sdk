# v2.first_mile.get_waybill

method: POST  path: /api/v2/first_mile/get_waybill

## Request Parameters

- first_mile_tracking_number_list (string[]) REQUIRED
  sample: ["CNF880344919515201212"]
  desc: The first mile tracking number that you want to print waybill.limit [1, 50]

## Response Parameters

waybill (file): <p>The waybill file.</p>

## Response Sample

```json
If Success, this api will return a waybill file.
If Fail, this api will return the error message as the example below.
{
    "error":"xxxx",
    "message":" .......",
    "request_id":"814468c0f07157681b78f6f0b58030db"
}
```
