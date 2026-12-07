# v2.first_mile.get_tracking_number_list

method: GET  path: /api/v2/first_mile/get_tracking_number_list

## Request Parameters

- from_date (string) REQUIRED
  sample: 2020-01-01
  desc: The start time of declare_date.
- to_date (string) REQUIRED
  sample: 2020-12-29
  desc: The end time of declare_date.
- page_size (int) REQUIRED
  sample: 10
  desc: Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., per
- cursor (string) REQUIRED
  sample: ""
  desc: Specifies the starting entry of data to return in the current call. Default is "". If data is more than one page, the offset can be some entry to star

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
response (object): Detail informations you are querying.
  more (boolean): This is to indicate whether the order list is more than one page. If this value is true, you may want to continue to che
  first_mile_tracking_number_list (object[]): The first-mile tracking number.
    first_mile_tracking_number (string): <p>The first-mile tracking number.</p>
    status (string): <p>The logistics status for bound orders.</p><p><br /></p><p>NOT_AVAILABLE status means that First Mile Tracking Number 
    declare_date (string): <p>The specified delivery date.</p>
  next_cursor (string): If more is true, you should pass the next_cursor in the next request as cursor. The value of next_cursor will be empty s

## Response Sample

```json
{
    "request_id": "YsmmEesFTPEUfSVeqvVmwOrplMpgulHB",
    "error": "",
    "message": "",
    "response": {
        "first_mile_tracking_number_list": [
            {
                "first_mile_tracking_number": "CNF029419739732200105",
                "status": "INIT",
                "declare_date": "2020-01-05"
            },
            {
                "first_mile_tracking_number": "CNF835267962406200105",
                "status": "INIT",
                "declare_date": "2020-01-05"
            },
            {
                "first_mile_tracking_number": "CNF046253505291200105",
                "status": "INIT",
                "declare_date": "2020-01-05"
            },
            {
                "first_mile_tracking_number": "CNF104288894761200105",
                "status": "INIT",
                "declare_date": "2020-01-05"
            },
            {
                "first_mile_tracking_number": "CNF663221907985200109",
                "status": "INIT",
                "declare_date": "2020-01-09"
            },
            {
                "first_mile_tracking_number": "CNF631273520886200109",
                "status": "INIT",
                "declare_date": "2020-01-09"
            },
            {
                "first_mile_tracking_number": "CNF588436844110200109",
                "status": "INIT",
                "declare_date": "2020-01-09"
            },
            {
                "first_mile_tracking_number": "CNF827322407071200109",
                "status": "INIT",
                "declare_date": "2020-01-09"
            },
            {
                "first_mile_tracking_number": "CNF373799546176200109",
                "status": "INIT",
                "declare_date": "2020-01-09"
            },
            {
                "first_mile_tracking_number": "CNF669145469854200109",
                "status": "INIT",
                "declare_date": "2020-01-09"
            }
        ],
        "more": true,
        "next_cursor": "10"
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/first_mile/get_tracking_number_list?access_token=access_token&cursor=%22%22&from_date=2020-01-01&page_size=10&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp&to_date=2020-12-29")
.asString();
```
