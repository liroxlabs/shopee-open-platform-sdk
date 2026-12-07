# v2.returns.dispute

method: POST  path: /api/v2/returns/dispute

## Request Parameters

- return_sn (string) REQUIRED
  sample: 24112301K66SQXM
  desc: The serial number of return.
- email (string) REQUIRED
  sample: test@example.com
  desc: <p>The email address.</p>
- dispute_reason_id (int32) REQUIRED
  sample: 50
  desc: <p>The dispute reason id.<br /></p><p>Please call&nbsp;v2.returns.get_return_dispute_reason to get it.</p>
- image_list (object[]) REQUIRED
  desc: <p>Determines whether image submission is mandatory for the dispute request - mandatory input field for all dispute reasons except "Did not receive th
    - module_index (int32) REQUIRED
      sample: 1
      desc: <p>The module_index of current evidence module returned by get_return_dispute_reason API.</p>
    - requirement (string) REQUIRED
      sample: Photo(s) or Video of unboxing the returned parcel with the consignment note (Airway Bill).
      desc: <p>The requirement content of current evidence module returned by get_return_dispute_reason API.</p>
    - image_url (string[]) REQUIRED
      sample: ["https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_e9c9e5473d3345d08671a8cc3bc1a6de.jpg","htt
      desc: <p>The image URLs of current evidence module. It is recommended to pass in the URL returned by convert_image API.<br /></p>
- dispute_text_reason (string) REQUIRED
  sample: Received return item(s), buyer's claim incorrect
  desc: <p>The content of dispute reason.</p>

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.</p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
response (object): 
  return_sn (string): <p>The serial number of return.</p>
  msg (string): 

## Response Sample

```json
{
	"request_id": "33e099960cdf420393ca5d5c35016f6d",
	"error": " ",
	"message": " ",
	"response": {
		"return_sn": "200203171852695",
                "msg":"dispute return success"

	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/returns/dispute?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"dispute_reason_id\": 50,
   \"dispute_text_reason\": \"Received return item(s), buyer's claim incorrect\",
   \"email\": \"test@example.com\",
   \"image_list\": [
      {
         \"image_url\": [
            \"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_e9c9e5473d3345d08671a8cc3bc1a6de.jpg\",
            \"https://fileproxy.scsusercontent.com/api/v2/files/c2hvcGVlLWRyYzAx/bf10d801_1733e9f051994b56ae748d4ebd40d0ee.jpg\"
         ],
         \"module_index\": 1,
         \"requirement\": \"Photo(s) or Video of unboxing the returned parcel with the consignment note (Airway Bill).\"
      }
   ],
   \"return_sn\": \"24112301K66SQXM\"
}")
.asString();
```
