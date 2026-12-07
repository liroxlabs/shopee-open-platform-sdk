# v2.public.refresh_access_token

method: POST  path: /api/v2/auth/access_token/get

## Request Parameters

- refresh_token (string) REQUIRED
  sample: 4c7259534969484e71734d695a6e6d55
  desc: <p>Use refresh_token to get a new access_token.&nbsp;Each refresh_token is valid for 30 days, and can only be used once by either a shop_id or merchan
- partner_id (int64) REQUIRED
  sample: 2001887
  desc: <p>The partner_id obtained from the App. This partner_id is inserted into the body.</p>
- shop_id (int64) REQUIRED
  sample: 322300222
  desc: <p>The shop_id that granted authorization to your App. Only the shop_id&nbsp;or&nbsp;merchant_id or supplier_id or user_id can be selected as the inpu
- merchant_id (int64) REQUIRED
  desc: <p>The merchant_id that granted authorization to your App. Only the shop_id&nbsp;or&nbsp;merchant_id or supplier_id or user_id can be selected as the 
- supplier_id (int64) REQUIRED
  desc: <p>The supplier_id that granted authorization to your App. Only the shop_id&nbsp;or&nbsp;merchant_id or supplier_id or user_id can be selected as the 
- user_id (int64) REQUIRED
  desc: <p>The user_id that granted authorization to your App. Only the shop_id&nbsp;or&nbsp;merchant_id or supplier_id or user_id can be selected as the inpu
- principal_id (int64) REQUIRED
  desc: <p>Shopee's unique identifier for a principal.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
partner_id (int64): <p>Returned when the API call is successful. The partner_id you used for this refresh.<br /></p>
principal_id (int64): <p>Returned when the API call is successful.The principal_id for this refresh.</p>
shop_id (int64): <p>Returned when the API call is successful. The shop_id for this refresh.<br /></p>
merchant_id (int64): <p>Returned when the API call is successful. The merchant_id for this refresh.<br /></p>
supplier_id (int64): <p>Returned when the API call is successful. The supplier_id for this refresh.</p>
user_id (int64): <p>Returned when the API call is successful. The user_id for this refresh.</p>
access_token (string): <p>Returned when the API call is successful. Each new access_token is a dynamic token that can be used multiple times. I
refresh_token (string): <p>New refresh_tokenReturned when the API call is successful. Use a refresh_token to get a new access_token. Each refres
expire_in (timestamp): <p>Returned when the API call is successful. The validity period of the access_token, in seconds.<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "83089a02e46d77b64882c0c93aba5267",
    "partner_id": 2001887,
    "shop_id": 322300222,
    "access_token": "71594a4c54537649697341796363674a",
    "refresh_token": "516c6b577753554375764a63704d7245",
    "expire_in": 14400
}

```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/auth/access_token/get?partner_id=partner_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"partner_id\": 2001887,
   \"refresh_token\": \"4c7259534969484e71734d695a6e6d55\",
   \"shop_id\": 322300222
}")
.asString();
```
