# v2.product.reply_comment

method: POST  path: /api/v2/product/reply_comment

## Request Parameters

- comment_list (object[]) REQUIRED
  desc: The list of comment. The limit is between 1 and 100.
    - comment_id (int) REQUIRED
      sample: 1540927
      desc: The identity of comment.
    - comment (string) REQUIRED
      sample: Your smile is the direction of our efforts, welcome to your next visit！
      desc: The content of the comment.

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
response (object): Detail informations you are querying.
  result_list (object[]): The result list of the request comment list.
    comment_id (int): The identity of comment.
    fail_error (string): Indicate error details if one element hit error.
    fail_message (string): Indicate error type if one element hit error.
warning (string[]): Indicate warning message you should take care.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "response": {
        "result_list": [
            {
                "comment_id": 1540927
            }
        ]
    },
    "request_id": "3e0976b06baa4e059b278ef1fdae1f01"
}
```
