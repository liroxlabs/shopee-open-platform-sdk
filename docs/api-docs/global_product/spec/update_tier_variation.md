# v2.global_product.update_tier_variation

method: POST  path: /api/v2/global_product/update_tier_variation

## Request Parameters

- global_item_id (int64) REQUIRED
  sample: 2200146923
  desc: ID of global item.
- model_list (object[]) REQUIRED
    - model_id (int64) REQUIRED
      sample: 1002066586922
      desc: <p>ID of model<br /></p>
    - tier_index (int32) REQUIRED
      desc: <p>Model's tier_variation<br /></p>
- standardise_tier_variation (object[]) REQUIRED
  desc: <p>item standardise tier variation&nbsp;</p><p>There is at least one standardise_tier_variation and&nbsp;tier_variation<br /></p>
    - variation_id (int) REQUIRED
      desc: <p>standardise tier variation ID<br /></p>
    - variation_name (string) REQUIRED
      desc: <p>standardise tier variation name<br /></p>
    - variation_group_id (int) REQUIRED
      desc: <p>standardise tier variation group ID<br /></p>
    - variation_option_list (object[]) REQUIRED
      desc: <p>standardise tier variation option list<br /></p>
        - variation_option_id (int) REQUIRED
        - variation_option_name (string) REQUIRED
        - image_id (string) REQUIRED

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "98eae35efff24dd0974c21a847127184"
}
```
