# v2.logistics.set_address_config

method: POST  path: /api/v2/logistics/set_address_config

## Request Parameters

- show_pickup_address (boolean) REQUIRED
  sample: true
  desc: Definite show pickup address or not.
- address_type_config (object) REQUIRED
  desc: The config of your shop addres.
    - address_id (int64) REQUIRED
      sample: 1234
      desc: The identifier id of the address.
    - address_type (string[]) REQUIRED
      sample: ["PICKUP_ADDRESS", "RETURN_ADDRESS"]
      desc: <p>The type of address. Available values: DEFAULT_ADDRESS, PICKUP_ADDRESS, RETURN_ADDRESS, INBOUND_PICKUP_ADDRESS.</p>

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
