# v2.product.update_tier_variation

method: POST  path: /api/v2/product/update_tier_variation

## Request Parameters

- item_id (int64) REQUIRED
  sample: 1000
  desc: ID of item.
- model_list (object[]) REQUIRED
  desc: <p>Item's model list</p>
    - model_id (int64) REQUIRED
      sample: 1002066586922
      desc: <p>ID of model</p>
    - tier_index (int64[]) REQUIRED
      sample: [1,1]
      desc: <p>Model's tier_variation</p>
- standardise_tier_variation (object[]) REQUIRED
  desc: <p>&nbsp;item standardise tier variation<br />&nbsp;There is at least one standardise_tier_variation and&nbsp;tier_variation&nbsp;<br /></p>
    - variation_id (int64) REQUIRED
      desc: <p>standardise tier variation ID<br /></p>
    - variation_name (string) REQUIRED
      desc: <p>standardise tier variation name<br /></p>
    - variation_group_id (int64) REQUIRED
      desc: <p>standardise tier variation group id<br /></p>
    - variation_option_list (object[]) REQUIRED
      desc: <p>standardise tier variation option list<br /></p>
        - variation_option_id (int64) REQUIRED
          desc: <p>standardise tier variation option ID<br /></p>
        - variation_option_name (string) REQUIRED
          desc: <p>standardise tier variation option value<br /></p>
        - image_id (string) REQUIRED
          desc: <p>ID of image</p>

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"warning": "-",
	"request_id": "-"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.uat.shopeemobile.com/api/v2/product/update_tier_variation?sign=sign&access_token=access_token&timestamp=timestamp&shop_id=shop_id&partner_id=partner_id")
.header("Content-Type","application/json")
.body("{
   \"item_id\": 1000,
   \"tier_variation\": [
      {
         \"name\": \"-\",
         \"option_list\": [
            {
               \"image\": {
                  \"image_id\": \"-\"
               },
               \"option\": \"-\"
            }
         ]
      }
   ]
}")
.asString();
```
