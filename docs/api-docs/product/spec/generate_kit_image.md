# v2.product.generate_kit_image

method: POST  path: /api/v2/product/generate_kit_image

## Request Parameters

- component_list (object[]) REQUIRED
  desc: <p>Please send up until 9 components.</p>
    - component_item_id (int64) REQUIRED
      desc: <p>ID of the item that composes this kit model.</p>
    - component_model_id (int64) REQUIRED
      desc: <p>ID of the model that composes this kit model.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.&lt;path&gt;&lt;/path&gt;&lt;path&gt;&lt;/path&gt;<br /></p>
response (object): 
  kit_image (string): <p>generated kit image</p>

## Response Sample

```json
(none)
```
