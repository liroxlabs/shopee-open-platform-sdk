# v2.product.get_item_list_by_content_diagnosis

method: POST  path: /api/v2/product/get_item_list_by_content_diagnosis

## Request Parameters

- page_size (int32) REQUIRED
  sample: 5
  desc: <p>the size of one page.&nbsp;Max=48<br /></p>
- offset (string) REQUIRED
  sample: ""
  desc: <p>Specifies the starting entry of data to return in the current call. Default is empty. if data is more than one page, the offset can be some entry t
- quality_level (int32[]) REQUIRED
  sample: [1,2]
  desc: <p>Item's latest content quality level. Applicable values:</p><p>1: TO_BE_IMPROVED<br />2: QUALIFIED<br />3: EXCELLENT</p>
- issue_type (int32[]) REQUIRED
  sample: [1,2,3,4,5,6,7,8,9,10,11]
  desc: <p>Item's content issue. Applicable values:&nbsp;</p><p>1: TOO_FEW_IMAGES<br />2: WRONG_CATEGORY<br />3: TOO_FEW_ATTRIBUTES_FOR_QUALIFIED<br />4: LACK

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
warning (string): <p>Indicate waring details if hit waring. Empty if no waring happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking<br /></p>
response (object): 
  item_list (object[]): 
    item_id (int64): <p>Shopee's unique identifier for an item.<br /></p>
    quality_level (int32): <p>Item's latest content quality level. Applicable values:<br />0: NONE (No quality level for item in SELLER_DELETE / SH
    unfinished_task (object[]): 
      issue_type (int32): <p>Item's content issue. Applicable values:<br /></p><p>1: TOO_FEW_IMAGES<br />2: WRONG_CATEGORY<br />3: TOO_FEW_ATTRIBU
      suggestion (string): <p>System&nbsp;suggestion for item's content issue. Applicable values:</p><p>Add at least 3 images</p><p>Adopt suggested
  total_count (int64): <p>Total num of items match condition.<br /></p>
  has_next_page (boolean): <p>This is to indicate whether the item list is more than one page. If this value is true, you may want to continue to c
  next_offset (string): <p>If has_next_page is true, this value need set to next request.offset<br /></p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"warning": "",
	"request_id": "7c2998c41e6e2f21b60ed29ffb786100:01000054f0a3a783:00000050d2a0ccaa",
	"response": {
		"item_list": [
			{
				"item_id": 2150094574,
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
						"issue_type": 6,
						"suggestion": "Add brand info"
					}
				]
			},
			{
				"item_id": 2200146625,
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
						"issue_type": 6,
						"suggestion": "Add brand info"
					}
				]
			},
			{
				"item_id": 2200147334,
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
						"issue_type": 6,
						"suggestion": "Add brand info"
					}
				]
			},
			{
				"item_id": 3100134130,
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
				"item_id": 3202976219,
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
			}
		],
		"total_count": 10,
		"next_offset": "3503522871,1717384659,3503522871"
	}
}
```
