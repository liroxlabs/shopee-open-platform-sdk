# v2.global_product.get_size_chart_list 

method: GET  path: /api/v2/global_product/get_size_chart_list

## Request Parameters

- category_id (int64) REQUIRED
  sample: 100087
- page_size (int32) REQUIRED
  sample: 10
- cursor (string) REQUIRED
  sample: ""

## Response Parameters

error (string): 
message (string): 
warning (string): 
request_id (string): 
response (object): 
  size_chart_list (object[]): 
    size_chart_id (int): 
  total_count (int): 
  next_cursor (string): 

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "8a7d65b766b436dd2422f48cef581020:02000076382d9b5f:010000e448da4e30",
    "response": {
        "next_offset": "",
        "size_chart_list": [
            {
                "size_chart_id": 700024641
            },
            {
                "size_chart_id": 700024613
            },
            {
                "size_chart_id": 700024605
            }
        ],
        "total_count": 3
    },
    "warning": ""
}
```

## Request Sample (Java)

```java
{
    "category_id": 100087,
    "page_size": 2,
    "cursor": "AAAAAAAAAAI="
}
```
