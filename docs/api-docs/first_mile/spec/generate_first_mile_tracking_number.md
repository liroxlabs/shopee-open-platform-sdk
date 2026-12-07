# v2.first_mile.generate_first_mile_tracking_number

method: POST  path: /api/v2/first_mile/generate_first_mile_tracking_number

## Request Parameters

- declare_date (string) REQUIRED
  sample: 2020-12-20
  desc: This field is used for seller to specify the declare time.
- quantity (int) REQUIRED
  sample: 1
  desc: The number of first-mile tracking numbers generated. Up to 20 first-mile tracking numbers can be generated for one declaration day.

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
response (object): Detail informations you are querying.
  first_mile_tracking_number_list (string[]): The list of first mile tracking number that you generate

## Response Sample

```json
{
    "request_id": "tmQIaCubxLdmeCACVpdNfWDFuQdfQrMz",
    "error": "",
    "message": "",
    "response": {
        "first_mile_tracking_number_list": [
            "CNF487059659800210120"
        ]
    }
}
```
