# v2.logistics.get_mass_tracking_number

method: POST  path: /api/v2/logistics/get_mass_tracking_number

## Request Parameters

- package_list (object[]) REQUIRED
  desc: <p>The list of packages you want to get tracking number. limit [1, 50].</p>
    - package_number (string) REQUIRED
      desc: <p>Shopee's unique identifier for the package under an order. You should't fill the field with empty string when there isn't a package number.</p>
- response_optional_fields (string) REQUIRED
  sample: first_mile_tracking_number
  desc: <p>Indicate response fields you want to get. Please select from the below response parameters. If you input an object field, all the params under it w

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
response (object): Detail informations you are querying.
  success_list (object[]): <p>Success package list.</p>
    package_number (string): <p>Shopee's unique identifier for the package under an order.</p>
    tracking_number (string): <p>The tracking number of this order.</p>
    plp_number (string): <p>The unique identifier for package of BR correios.</p>
    first_mile_tracking_number (string): <p>The first mile tracking number of the order. Only for Cross Border Seller</p>
    last_mile_tracking_number (string): <p>The last mile tracking number of the order. Only for Cross Border BR seller.</p>
    hint (string): <p>Indicate hint information if cannot get some fields under special scenarios. For example, cannot get tracking_number 
    pickup_code (string): <p>For drivers to quickly identify parcel to be picked up.&nbsp;Only returned for instant+sameday orders.</p>
  fail_list (object[]): <p>Fail package list.</p>
    package_number (string): <p>Shopee's unique identifier for the package under an order.</p>
    fail_reason (string): <p>Reason for failure.</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "e3e3e7f32c4a856160b267936ce7f001:0100029794634be6:00000008c9316e17",
    "response": {
        "fail_list": [],
        "success_list": [
            {
                "first_mile_tracking_number": "",
                "hint": "",
                "package_number": "OFG121578896133442",
                "pickup_code": "",
                "tracking_number": "811000835390"
            }
        ]
    }
}
```
