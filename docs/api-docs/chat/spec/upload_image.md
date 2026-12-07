# v2.sellerchat.upload_image

method: POST  path: /api/v2/sellerchat/upload_image

## Request Parameters

- file (file) REQUIRED
  limits: jpg,jpeg,png,gif
  desc: can only support "jpg","jpeg","png","gif".The maximum limit is 10M

## Response Parameters

- error (string)
   Indicate error type if hit error. Empty if no error happened.
- message (string)
   Indicate error details if hit error. Empty if no error happened.
- request_id (string)
   The identifier for an API request for error tracking.
- response (object)
   result content
  - url (string)
     the full image URL
  - thumbnail (string)
     the thumbnail image URL
  - file_server_id (int)
     Image file service id.
  - thumb_height (int)
     The height of the thumbnail.
  - thumb_width (int)
     The width of the thumbnail.
  - url_hash (string)
     Image url id.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "9ebdca61cadb02bc00b293ec45048a20",
    "response": {
        "file_server_id": 0,
        "thumb_height": 220,
        "thumb_width": 330,
        "thumbnail": "https://cf.shopee.com.my/file/633bfa78283de791d5d6766d0226421c_tn_dynamic",
        "url": "https://cf.shopee.com.my/file/633bfa78283de791d5d6766d0226421c",
        "url_hash": "633bfa78283de791d5d6766d0226421c"
    }
}
```
