# v2.sellerchat.delete_message

method: POST  path: /api/v2/sellerchat/delete_message

## Request Parameters

- message_id (string) REQUIRED
  desc: Recall Message rule is followed by region as below: BR ON (10min) ID ON (10min) PH ON (10min) SG ON (10min) TH ON (3min) TW OFF VN&nbsp;&nbsp;OFF MY O…
- message_type (string) REQUIRED
  desc: text/sticker/image/item/order
- business_type (int32) optional
  desc: If this parameter is not passed, the default value is 0 0 is for seller buyer chat 11 is for seller affiliate chat
- conversation_id (int64) optional
  desc: if&nbsp;business_type is not 0. this field is required. the specific conversation needed to request

## Response Parameters

- error (string)
   error case
- message (string)
   error description
- request_id (string)
- response (object)
   result content

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"request_id": "-",
	"response": {}
}
```
