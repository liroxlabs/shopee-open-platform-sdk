# v2.first_mile.get_channel_list

method: GET  path: /api/v2/first_mile/get_channel_list

## Request Parameters

- region (string) REQUIRED
  sample: CN
  desc: <p>Use this field to specify the region you want to ship parcel. Available value: CN, KR</p>

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
response (object): Detail informations you are querying.
  logistics_channel_list (object[]): 
    logistics_channel_id (int): The identity of logistic channel.
    logistics_channel_name (string): The name of logistic channel.
    shipment_method (string): <p>The shipment method for bound orders.Available values: pickup, dropoff, self_deliver.</p>

## Response Sample

```json
{
    "request_id": "BzadQEPmuYhHPhkzhuKDeRhZuFYLFRBC",
    "error": "",
    "message": "",
    "response": {
        "logistics_channel_list": [
            {
                "shipment_method": "dropoff",
                "logistics_channel_id": 1,
                "logistics_channel_name": "金岸物流"
            },
            {
                "shipment_method": "dropoff",
                "logistics_channel_id": 2,
                "logistics_channel_name": "海带宝"
            },
            {
                "shipment_method": "dropoff",
                "logistics_channel_id": 3,
                "logistics_channel_name": "斑马物流"
            },
            {
                "shipment_method": "dropoff",
                "logistics_channel_id": 4,
                "logistics_channel_name": "信丰物流"
            },
            {
                "shipment_method": "dropoff",
                "logistics_channel_id": 5,
                "logistics_channel_name": "宜送物流"
            }
        ]
    }
}
```
