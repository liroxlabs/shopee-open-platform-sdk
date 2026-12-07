# v2.logistics.delete_address

method: POST  path: /api/v2/logistics/delete_address

## Request Parameters

- address_id (int) REQUIRED
  sample: 14278
  desc: The identity of address you want to delete.

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "KweCvVFAzQPRcmSDEoDfqpVWQyJrAUsW"
}
```
