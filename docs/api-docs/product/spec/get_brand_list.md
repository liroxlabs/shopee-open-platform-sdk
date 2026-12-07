# v2.product.get_brand_list

method: GET  path: /api/v2/product/get_brand_list

## Request Parameters

- offset (int64) REQUIRED
  sample: 0
  desc: Specifies the starting entry of data to return in the current call. Default is 0. If data is more than one page,this field needs to be replaced with "
- page_size (int64) REQUIRED limits=[1,100]
  sample: 10
  desc: the size of one page.Max=100
- category_id (int64) REQUIRED
  sample: 12345
  desc: ID of category.
- status (int64) REQUIRED
  sample: 1
  desc: Brand status , 1: normal brand, 2: pending brand
- language (string) REQUIRED
  sample: zh-hans
  desc: <p>If language is not uploaded, the default language=en, the following are the languages supported by different markets SG: en ; MY: en / ms-my / zh-h

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Indicate waring details if hit waring. Empty if no waring happened.
request_id (string): The identifier for an API request for error tracking
response (object): 
  brand_list (object[]): 
    original_brand_name (string): Original name of brand
    brand_id (int64): 
    display_brand_name (string): Display name of brand
  has_next_page (boolean): This is to indicate whether the item list is more than one page. If this value is true, you may want to continue to chec
  next_offset (int64): If has_next_page is true, this value need set to next request.offset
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
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/get_brand_list?sign=sign&partner_id=partner_id&language=zh-hans&access_token=access_token&timestamp=timestamp&shop_id=shop_id&status=1&page_size=10&offset=0&category_id=12345")
.asString();
```
