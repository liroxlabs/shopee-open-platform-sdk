# v2.media_space.get_video_upload_result

method: GET  path: /api/v2/media_space/get_video_upload_result

## Request Parameters

- video_upload_id (string) REQUIRED
  sample: sg_90ce045e-fd92-4f0b-97a4-eda40546cd9f_000000

## Response Parameters

message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  status (string): Current status of this video upload session. could be: INITIATED(waiting for part uploading and/or the complete_video_up
  video_info (object): Transcoded video info, will be present if status is SUCCEEDED.
    video_url_list (object[]): Video playback URL list.
      video_url_region (string): The region of this video URL.
      video_url (string): Video playback URL.
    thumbnail_url_list (object[]): Video thumbnail image URL list.
      image_url_region (string): The region of this image URL.
      image_url (string): Image display URL.
    duration (uint64): Duration of this video, in seconds.
  message (string): Detail error message if video uploading/transcoding failed.
error (string): Indicate error type if hit error. Empty if no error happened.
warning (string): Warning message.

## Response Sample

```json
{
  "error":"",
  "message": "",
  "request_id": "11f7272477404b9989ba77183656e8b7",
  "response": {
    "status": "SUCCEEDED",
    "message": "success",
    "video_info": {
      "video_url_list": [
        {
          "video_url_region": "TW",
          "video_url": "https://cvf.shopee.tw/file/ddb50833eee1c9fda5c522a2e6fc0ea6"
        },
        {
          "video_url_region": "VN",
          "video_url": "https://cvf.shopee.vn/file/ddb50833eee1c9fda5c522a2e6fc0ea6"
        },
        {
          "video_url_region": "PH",
          "video_url": "https://cvf.shopee.ph/file/ddb50833eee1c9fda5c522a2e6fc0ea6"
        },
        {
          "video_url_region": "TH",
          "video_url": "https://cvf.shopee.co.th/file/ddb50833eee1c9fda5c522a2e6fc0ea6"
        },
        {
          "video_url_region": "ID",
          "video_url": "https://cvf.shopee.co.id/file/ddb50833eee1c9fda5c522a2e6fc0ea6"
        },
        {
          "video_url_region": "MY",
          "video_url": "https://cvf.shopee.com.my/file/ddb50833eee1c9fda5c522a2e6fc0ea6"
        },
        {
          "video_url_region": "BR",
          "video_url": "https://cvf.shopee.com.br/file/ddb50833eee1c9fda5c522a2e6fc0ea6"
        },
        {
          "video_url_region": "SG",
          "video_url": "https://cvf.shopee.sg/file/ddb50833eee1c9fda5c522a2e6fc0ea6"
        }
      ],
      "thumbnail_url_list": [
        {
          "image_url_region": "TW",
          "image_url": "https://cf.shopee.tw/file/75eba55932c987851abc39895047dd54"
        },
        {
          "image_url_region": "VN",
          "image_url": "https://cf.shopee.vn/file/75eba55932c987851abc39895047dd54"
        },
        {
          "image_url_region": "PH",
          "image_url": "https://cf.shopee.ph/file/75eba55932c987851abc39895047dd54"
        },
        {
          "image_url_region": "TH",
          "image_url": "https://cf.shopee.co.th/file/75eba55932c987851abc39895047dd54"
        },
        {
          "image_url_region": "ID",
          "image_url": "https://cf.shopee.co.id/file/75eba55932c987851abc39895047dd54"
        },
        {
          "image_url_region": "MY",
          "image_url": "https://cf.shopee.com.my/file/75eba55932c987851abc39895047dd54"
        },
        {
          "image_url_region": "BR",
          "image_url": "https://cf.shopee.com.br/file/75eba55932c987851abc39895047dd54"
        },
        {
          "image_url_region": "SG",
          "image_url": "https://cf.shopee.sg/file/75eba55932c987851abc39895047dd54"
        }
      ],
      "duration": 15
    }
  }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/media_space/get_video_upload_result?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp&video_upload_id=sg_90ce045e-fd92-4f0b-97a4-eda40546cd9f_000000")
.asString();
```
