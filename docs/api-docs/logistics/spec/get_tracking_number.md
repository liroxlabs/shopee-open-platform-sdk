# v2.logistics.get_tracking_number

method: GET  path: /api/v2/logistics/get_tracking_number

## Request Parameters

- order_sn (string) REQUIRED
  sample: 201214JASXYXY6
  desc: Shopee's unique identifier for an order.
- package_number (string) REQUIRED
  desc: Shopee's unique identifier for the package under an order. You should't fill the field with empty string when there isn't a package number.
- response_optional_fields (string) REQUIRED
  sample: first_mile_tracking_number
  desc: Indicate response fields you want to get. Please select from the below response parameters. If you input an object field, all the params under it will

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
response (object): Detail informations you are querying.
  tracking_number (string): The tracking number of this order.
  plp_number (string): The unique identifier for package of BR correios.
  first_mile_tracking_number (string): The first mile tracking number of the order. Only for Cross Border Seller
  last_mile_tracking_number (string): The last mile tracking number of the order. Only for Cross Border BR seller.
  hint (string): Indicate hint information if cannot get some fields under special scenarios. For example, cannot get tracking_number whe
  pickup_code (string): <p>For drivers to quickly identify parcel to be picked up.&nbsp;Only returned for ID local orders who using instant+same

## Response Sample

```json
{
    "error": "",
    "message": "",
    "response": {
        "tracking_number": "MY200448706479IT",
        "first_mile_tracking_number": "CNF877146678717210312"
    },
    "request_id": "9d07076ffda5407bb7c559f0b82ed91e"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/logistics/get_tracking_number?partner_id=partner_id&order_sn=201214JASXYXY6&access_token=access_token&timestamp=timestamp&sign=sign&response_optional_fields=first_mile_tracking_number&shop_id=shop_id&package_number=-")
.asString();
```
