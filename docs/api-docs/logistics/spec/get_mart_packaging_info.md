# v2.logistics.get_mart_packaging_info

method: GET  path: /api/v2/logistics/get_mart_packaging_info

## Request Parameters


## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  enable (boolean): <p>Indicates whether the seller has enabled or disabled the packaging fee configuration.</p><p><b>True:</b>&nbsp;The sel
  dimension (object): <p>Returned only if&nbsp;enabled&nbsp;is set to&nbsp;True.</p>
    length (int32): <p>The length of the packaging in centimetres (cm).</p>
    width (int32): <p>The width of the packaging in centimetres (cm).</p>
    height (int32): <p>The height of the packaging in centimetres (cm).</p>
  packaging_fee (object): <p>Returned only if&nbsp;enabled&nbsp;is set to&nbsp;True.</p>
    value (float): <p>The packaging fee price in the seller's local currency.</p>

## Response Sample

```json
{
    "error":"",
    "message":"",
    "request_id":"e3e3e7f334afb1ec6b29b57e1285f801",
    "response": {
        "enable": true,
        "dimension": {
            "length": 15,
            "width": 15,
            "height": 15
        },
        "packaging_fee": {
            "value": 100.00
        }
    }
}
```
