# v2.product.get_comment

method: GET  path: /api/v2/product/get_comment

## Request Parameters

- item_id (int64) REQUIRED
  sample: 16509872
  desc: The identity of product item.
- comment_id (int64) REQUIRED
  sample: 120590834
  desc: The identity of comment.
- cursor (string) REQUIRED
  desc: Specifies the starting entry of data to return in the current call. Default is "". If data is more than one page, the offset can be some entry to star
- page_size (int32) REQUIRED
  sample: 10
  desc: Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., per

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
response (object): Detail informations you are querying.
  more (boolean): <p>This is to indicate whether the comment list is more than one page. If this value is true, you may want to continue t
  item_comment_list (object[]): The comment data list of the items.
    order_sn (string): Shopee's unique identifier for an order.
    comment_id (string): The identity of comment.
    comment (string): The content of the comment.
    buyer_username (string): The username of the buyer who posted the comment.
    item_id (int64): The commented item's id
    model_id (int64): <p>Shopee's unique identifier for a model of an item. It will only return 0 now.&nbsp;</p><p><b>Will be offline on <font
    rating_star (int32): Buyer's rating for the item.
    editable (string): The editable status of the comment. The value may be one of  EXPIRED/EDITABLE/HAVE_EDIT_ONCE.
    hidden (boolean): The comment is hidden or not.
    create_time (timestamp): The create time of the comment.
    comment_reply (object): The reply of the comment.
      reply (string): The content of reply.
      hidden (boolean): The comment reply is hidden or not.
      create_time (timestamp): <p>The time the seller replied to the comment.</p>
    model_id_list (int64[]): <p>List of model id of the buyer's purchase corresponding to the comment.&nbsp;</p>
    media (object): 
      image_url_list (string[]): <p>List of image url uploaded by the buyer in the comment.</p>
      video_url_list (string[]): <p>List of video url uploaded by the buyer in the comment.</p>
  next_cursor (string): If more is true, you should pass the next_cursor in the next request as cursor. The value of next_cursor will be empty s

## Response Sample

```json
{
  "error": "",
  "message": "",
  "response": {
    "item_comment_list": [
      {
        "comment_id": 120590834,
        "comment": "Very nice",
        "buyer_username": "tom",
        "order_sn": "200922CTK2J6KN",
        "item_id": 16509872,
        "model_id": 0,
        "create_time": 1603153057,
        "rating_star": 5,
        "editable": "EDITABLE",
        "hidden": false,
        "cmt_reply": {
          "reply": "Thank you for your support. Look forward to your next visit.",
          "hidden": false
        }
      }
    ],
    "more": true,
    "next_cursor": "20"
  },
  "request_id": "3e0976b06baa4e059b278ef1fdae1f01"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/get_comment?shop_id=shop_id&partner_id=partner_id&timestamp=timestamp&comment_id=120590834&page_size=10&item_id=16509872&access_token=access_token&sign=sign")
.asString();
```
