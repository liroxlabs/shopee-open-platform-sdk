# v2.livestream.get_item_set_list

method: GET  path: /api/v2/livestream/get_item_set_list

## Request Parameters

- offset (int32) REQUIRED
  sample: 0
  desc: <p>Specifies the starting entry of data to return in the current call. Default is 0, if data is more than one page, the offset can be some entry to st
- page_size (int32) REQUIRED
  sample: 10
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 
- keyword (string) REQUIRED
  sample: set
  desc: <p>Search the item set with it's name matching the keyword.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  more (boolean): <p>This is to indicate whether the list is more than one page. If this value is true, you may want to continue to check 
  next_offset (int64): <p>If more is true, this value need set to next request offset.</p>
  list (object[]): 
    item_set_id (int64): <p>The identifier of the item set.</p>
    item_set_name (string): <p>The name of the item set.</p>
    item_count (int64): <p>The number of items in this item set.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "ae9e59cf358b59d7f940552176cb9d01",
	"response": {
		"more": true,
		"next_offset": 10,
		"list": [
			{
				"item_set_id": 1,
				"item_set_name": "set",
				"item_count": 10
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/livestream/get_item_set_list?access_token=access_token&keyword=set&offset=0&page_size=10&partner_id=partner_id&sign=sign&timestamp=timestamp&user_id=user_id")
.asString();
```
