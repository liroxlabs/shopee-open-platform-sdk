# v2.voucher.delete_voucher

method: POST  path: /api/v2/voucher/delete_voucher

## Request Parameters

- voucher_id (int64) REQUIRED
  sample: 1104340665
  desc: The unique identifier for the voucher you want to delete.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier of the API request for error tracking.
response (object): Detail informations you are querying.
  voucher_id (int64): The unique identifier for the voucher it is being deleted.

## Response Sample

```json
{
    "response": {
        "voucher_id": 1104340665
    },
    "request_id": "034f813abf5e11eb9c4eacde48001122",
    "error": "",
    "message": ""
}
```
