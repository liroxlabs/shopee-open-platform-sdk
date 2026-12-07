# v2.public.get_token_by_resend_code

method: POST  path: /api/v2/public/get_token_by_resend_code

## Request Parameters

- resend_code (string) REQUIRED
  sample: resend5a4d6e6a7a745a767276586f53476849
  desc: the code in redirect url after you resend code in shop authorization management page. valid for one-time use, expires in 10minutes.

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error.
message (string): Indicate error details if hit error.
shop_id_list (int[]): Return when resend code in shop module
merchant_id_list (int[]): Return when resend code in merchant module
refresh_token (string): Use refresh_token to obtain new access_token. Valid for each shop_id and merchant_id respectively one-time use, expires 
access_token (string): The token for API access, using to identify your permission to the api. Valid for multiple use and expires in 4 hours.
expire_in (int): Access_token expiration time, unit is second.

## Response Sample

```json
 {
"request_id":"abdaweqweqweqe",
"shop_id_list":[123],
"refresh_token":"abcd",
"access_token":"abcd",
"expire_in":3600

}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/public/get_token_by_resend_code?partner_id=partner_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"resend_code\": \"resend5a4d6e6a7a745a767276586f53476849\"
}")
.asString();
```
