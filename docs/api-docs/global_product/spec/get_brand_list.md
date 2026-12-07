# v2.global_product.get_brand_list

method: GET  path: /api/v2/global_product/get_brand_list

## Request Parameters

- offset (int) REQUIRED
  sample: 1
  desc: Specifies the starting entry of data to return in the current call. Default is 0. if data is more than one page, the offset can be some entry to start
- page_size (int) REQUIRED limits=[1,100]
  sample: 10
  desc: the size of one page.
- category_id (int) REQUIRED
  sample: 12345
  desc: ID of category.
- status (int) REQUIRED
  sample: 1
  desc: Brand status , 1: normal brand, 2: pending brand.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Indicate waring details if hit waring. Empty if no waring happened.
request_id (string): The identifier for an API request for error tracking
response (object): 
  brand_list (object[]): 
    brand_id (int): Id of brand.
    original_brand_name (string): Original name of brand
    display_brand_name (string): Display name of brand
  has_next_page (boolean): This is to indicate whether the item list is more than one page. If this value is true, you may want to continue to chec
  next_offset (int): If has_next_page is true, this value need set to next request.offset
  is_mandatory (boolean): Whether is mandatory.
  input_type (string): <p>Input type: DROP_DOWN</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "6faac36a4a3242aabad2941e3acd7297",
    "response": {
        "brand_list": [
            {
                "brand_id": 2500139861,
                "original_brand_name": "nike",
                "display_brand_name": "nike"
            }
        ],
        "has_next_page": true,
        "next_offset": 10,
        "is_mandatory": false,
        "input_type":"TEXT_FILED"
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/global_product/get_brand_list?sign=sign&partner_id=partner_id&page_size=10&merchant_id=merchant_id&access_token=access_token&status=1&offset=1&category_id=12345&timestamp=timestamp")
.asString();
```
