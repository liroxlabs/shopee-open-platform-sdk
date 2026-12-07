# v2.product.register_brand

method: POST  path: /api/v2/product/register_brand

## Request Parameters

- original_brand_name (string) REQUIRED limits=[0,254]
  sample: Nike
  desc: Brand name, length<=254.
- category_list (int[]) REQUIRED limits=[1,50]
  sample: [16521,16522]
  desc: Category_id list for this brand, please input category in L1 or L2. Max input num of category_id is 50.
- product_image (object) REQUIRED
    - image_id_list (string[]) REQUIRED limits=[0,10)
      desc: Image Id of product image for this brand, max input num of file = 10 ,each file's length<=498. ID market is optional.
- app_logo_image_id (string) REQUIRED
  sample: 6373157f9408b42c8aacda1d63d3a209
  desc: Image_id  of logo for  app client,please input hashcode of this picture.
- brand_website (string) REQUIRED limits=[0,254]
  sample: www.nike.com
  desc: Official website of brand, length<=254.
- brand_description (string) REQUIRED limits=[0,254]
  sample: Our mission is what drives us to do everything possible to expand human potential. We do that by creating groundbreaking
  desc: The description of this brand, can input the information, length<=254.
- additional_information (string) REQUIRED limits=[0,254]
  sample: additional notes or comment can seller can add
  desc: Additional notes or comment can seller can add, length<=254.
- pc_logo_image_id (string) REQUIRED
  sample: 6373157f9408b42c8aacda1d63d3a209
  desc: Image_id  of logo for  pc client,please input hashcode of this picture.
- brand_region (string) REQUIRED
  sample: US
  desc: <p>origin region of brand.</p>
- licenses (object[]) REQUIRED
  desc: <p>For appeal blacklisted brand data</p>
    - file_name (string) REQUIRED
      sample: image.jpg
      desc: <p>Brand registration certificate image name, len &lt;&nbsp;254<br /></p>
    - file_hash (string) REQUIRED
      sample: 6373157f9408b42c8aacda1d63d3a209
      desc: <p>Image id of brand registration certificate image , max input num of file = 1 , each file's length&lt;=498<br /></p>
- brand_registration_website (string) REQUIRED
  sample: https://www.jumbomark.com/indonesia/trademark-registration/mischief-DID2019017755
  desc: <p>The link to brand registration website, It is mandatory when brand name hit blacklist.len&lt;254<br /></p>

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
response (object): 
  brand_id (int): The identity of brand.
  original_brand_name (string): Brand name

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "558ce5454c9b461aad47aa5cd8bb1e9f",
    "response":{
        "brand_id":1234,
        "original_brand_name":"brand_name"
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/product/register_brand?shop_id=shop_id&partner_id=partner_id&sign=sign&access_token=access_token&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"additional_information\": \"additional notes or comment can seller can add\",
   \"app_logo_image_id\": \"6373157f9408b42c8aacda1d63d3a209\",
   \"brand_country\": \"US\",
   \"brand_description\": \"Our mission is what drives us to do everything possible to expand human potential. We do that by creating groundbreaking sport innovations, by making our products more sustainably, by building a creative and diverse global team and by making a positive impact in communities where we live and work\",
   \"brand_website\": \"www.nike.com\",
   \"category_list\": [
      16521,
      16522
   ],
   \"original_brand_name\": \"Nike\",
   \"pc_logo_image_id\": \"6373157f9408b42c8aacda1d63d3a209\",
   \"product_image\": {
      \"image_id_list\": [
         \"-\"
      ]
   }
}")
.asString();
```
