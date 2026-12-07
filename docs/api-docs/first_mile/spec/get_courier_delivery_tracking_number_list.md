# v2.first_mile.get_courier_delivery_tracking_number_list

method: POST  path: /api/v2/first_mile/get_courier_delivery_tracking_number_list

## Request Parameters

- from_date (string) REQUIRED
  sample: 2024-10-01
  desc: <p>The start time of creation time. Format YYYY-MM-DD, in the shop region's local time. Required when from_timestamp and to_timestamp are not passed. 
- to_date (string) REQUIRED
  sample: 2024-10-28
  desc: <p>The end time of creation time. Format YYYY-MM-DD, in the shop region's local time. The whole day is included (until 23:59:59). Required when from_t
- time_range_type (string) REQUIRED
  sample: update_time
  desc: <p>The time field that the query range applies to and that results are sorted by. Available values: create_time, update_time. Defaults to create_time 
- from_timestamp (int64) REQUIRED
  sample: 1761696000
  desc: <p>Start of the query range, Unix timestamp in seconds. Must be passed together with to_timestamp. When passed, from_date and to_date are ignored.</p>
- to_timestamp (int64) REQUIRED
  sample: 1761782399
  desc: <p>End of the query range, Unix timestamp in seconds. Must be passed together with from_timestamp and must not be earlier than from_timestamp.</p>
- page_size (int64) REQUIRED
  sample: 10
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 
- cursor (string) REQUIRED
  sample: ""
  desc: <p>Specifies the starting entry of data to return in the current call. Default is "". If data is more than one page, the offset can be some entry to s

## Response Parameters

error (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  tracking_number_list (object[]): 
    binding_id (string): <p>The generated binding ID.</p>
    first_mile_tracking_number (string): <p>The generate first-mile tracking number, value might be blank.</p>
    status (string): <p>The logistics status for first-mile tracking number. Status could be:</p><p>CANCELED<br />CANCELING<br />DELIVERED<br
    reason (string): <p>Indicate the reason when Shopee failed to place courier order to 3PL (Kuaidi 100 supporting) or courier company cance
    declare_date (string): <p>The declare date of binding ID/first-mile tracking number.</p>
  more (boolean): <p>This is to indicate whether the tracking number list is more than one page. If this value is true, you may want to co
  next_cursor (string): <p>If more is true, you should pass the next_cursor in the next request as cursor. The value of next_cursor will be empt

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "317a860d25221bd255d8aa2e718e7300:04000014ae0c0981:0300024ff59aa73f",
    "response": {
        "more": false,
        "next_cursor": "",
        "tracking_number_list": [
            {
                "binding_id": "DCN240065737910MU",
                "declare_date": "2024-10-23",
                "first_mile_tracking_number": "",
                "status": "NOT_AVAILABLE"
            },
            {
                "binding_id": "DCN243847671461EU",
                "declare_date": "2024-10-23",
                "first_mile_tracking_number": "",
                "status": "NOT_AVAILABLE"
            },
            {
                "binding_id": "DCN244153350355GU",
                "declare_date": "2024-10-23",
                "first_mile_tracking_number": "",
                "status": "NOT_AVAILABLE"
            },
            {
                "binding_id": "DCN247810351044KU",
                "declare_date": "2024-10-23",
                "first_mile_tracking_number": "",
                "status": "NOT_AVAILABLE"
            },
            {
                "binding_id": "DCN248683500538OU",
                "declare_date": "2024-10-23",
                "first_mile_tracking_number": "",
                "status": "NOT_AVAILABLE"
            },
            {
                "binding_id": "DCN240492263001HU",
                "declare_date": "2024-10-21",
                "first_mile_tracking_number": "",
                "status": "NOT_AVAILABLE"
            },
            {
                "binding_id": "DCN249117217487NU",
                "declare_date": "2024-10-21",
                "first_mile_tracking_number": "",
                "status": "NOT_AVAILABLE"
            },
            {
                "binding_id": "DCN243600274945JU",
                "declare_date": "2024-10-18",
                "first_mile_tracking_number": "",
                "status": "NOT_AVAILABLE"
            },
            {
                "binding_id": "DCN245484954087LU",
                "declare_date": "2024-10-18",
                "first_mile_tracking_number": "",
                "status": "NOT_AVAILABLE"
            },
            {
                "binding_id": "DCN248699144540RU",
                "declare_date": "2024-10-18",
                "first_mile_tracking_number": "ZJS1729224232",
                "status": "ORDER_RECEIVED"
            }
        ]
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/first_mile/get_courier_delivery_tracking_number_list?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"cursor\": \"\\"\\"\",
   \"from_date\": \"2024-10-01\",
   \"page_size\": 10,
   \"to_date\": \"2024-10-28\"
}")
.asString();
```
