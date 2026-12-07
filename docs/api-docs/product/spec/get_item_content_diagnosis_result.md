# v2.product.get_item_content_diagnosis_result

method: POST  path: /api/v2/product/get_item_content_diagnosis_result

## Request Parameters

- item_id_list (int64[]) REQUIRED
  sample: [10760653,10943921]
  desc: <p>item_id list; limit [1,48]</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
warning (string): <p>Indicate waring details if hit waring. Empty if no waring happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  success_item_list (object[]): 
    item_id (int64): <p>Shopee's unique identifier for an item.<br /></p>
    quality_level (int32): <p>Item's latest content quality level. Applicable values:<br />0: NONE (No quality level for item in SELLER_DELETE / SH
    unfinished_task (object[]): 
      issue_type (int32): <p>Item's content issue. Applicable values:<br /></p><p>1: TOO_FEW_IMAGES  <br />2: WRONG_CATEGORY  <br />3: TOO_FEW_ATT
      suggestion (string): <p>System&nbsp;suggestion for item's content issue. Applicable values:</p><p>Add at least 3 images</p><p>Adopt suggested
  failure_item_list (object[]): 
    item_id (int64): <p>Shopee's unique identifier for an item.<br /></p>
    failed_reason (string): <p>Item's failure reason.</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "da1037d29ee6ace6d18aa6055d825a41:020000fbf46a4f4b:010000107ff628b4",
    "response": {
        "failure_item_list": [
            {
                "failed_reason": "Query failed due to invalid item ID. Please verify the ID and try again",
                "item_id": 843988729
            }
        ],
        "success_item_list": [
            {
                "item_id": 100760653,
                "quality_level": 3
            },
            {
                "item_id": 100957110,
                "quality_level": 2,
                "unfinished_task": [
                    {
                        "issue_type": 10,
                        "suggestion": "Add video"
                    },
                    {
                        "issue_type": 8,
                        "suggestion": "Add characters for name to 25~100"
                    },
                    {
                        "issue_type": 7,
                        "suggestion": "Add at least 100 characters or 1 image for description"
                    },
                    {
                        "issue_type": 11,
                        "suggestion": "Add at least 3 attributes"
                    }
                ]
            },
            {
                "item_id": 100918814,
                "quality_level": 1,
                "unfinished_task": [
                    {
                        "issue_type": 1,
                        "suggestion": "Add at least 3 images"
                    },
                    {
                        "issue_type": 3,
                        "suggestion": "Add at least 1 attribute"
                    }
                ]
            },
            {
                "item_id": 102202080,
                "quality_level": 0
            }
        ]
    },
    "warning": ""
}
```
