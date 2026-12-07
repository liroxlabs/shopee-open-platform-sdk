# v2.logistics.update_operating_hours

method: POST  path: /api/v2/logistics/update_operating_hours

## Request Parameters

- regular_operating_hour (object) REQUIRED
  desc: <p>Details of Pickup Operating Hours / Preferred Pickup Hours: You can skip this parameter if you are not updating the Pickup Operating Hours / Prefer
    - monday (object) REQUIRED
      desc: <p>Operating hours for Monday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - tuesday (object) REQUIRED
      desc: <p>Operating hours for Tuesday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - wednesday (object) REQUIRED
      desc: <p>Operating hours for Wednesday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - thursday (object) REQUIRED
      desc: <p>Operating hours for Thursday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - friday (object) REQUIRED
      desc: <p>Operating hours for Friday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - saturday (object) REQUIRED
      desc: <p>Operating hours for Saturday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - sunday (object) REQUIRED
      desc: <p>Operating hours for Sunday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - public_holiday (object) REQUIRED
      desc: <p>Operating hours for public holiday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
- special_operating_hour (object) REQUIRED
  desc: <p>Details of Special Operating Hours : You can skip this parameter if you are not creating Special Operating Hours or&nbsp;if you do not have access 
    - name (string) REQUIRED
      sample: 3.3 Campaign
      desc: <p>The name of Special Operating Hours</p>
    - start_date (string) REQUIRED
      sample: 2025-03-03
      desc: <p>The start date of the Special Operating Hours. The value should be within [today + 1] and [today + 365 days].</p>
    - end_date (string) REQUIRED
      sample: 2025-03-05
      desc: <p>The end date of the Special Operating Hours. The value should be within [start_date + 30 days]</p>
    - operating_hours (object[]) REQUIRED
      desc: <p>To specify the operating hours for each date</p>
        - date (string) REQUIRED
          sample: 2025-03-03
          desc: <p>Date: it should be include all date from start_date until end_date</p>
        - start_time (string) REQUIRED
          sample: 00:00
          desc: <p>Start time for operating hours on that date:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 23:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
        - enable (boolean) REQUIRED
          sample: true
          desc: <p>To specify this value as False if you're not operate on that date (close)</p>
- instant_operating_hour (object) REQUIRED
  desc: <p>Details of Instant Operating Hours : You can skip this parameter if you are not creating/updating Instant Operating Hours or&nbsp;if you do not hav
    - monday (object) REQUIRED
      desc: <p>Operating hours for Monday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - tuesday (object) REQUIRED
      desc: <p>Operating hours for Tuesday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - wednesday (object) REQUIRED
      desc: <p>Operating hours for Wednesday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - thrusday (object) REQUIRED
      desc: <p>Operating hours for Thursday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - friday (object) REQUIRED
      desc: <p>Operating hours for Friday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - saturday (object) REQUIRED
      desc: <p>Operating hours for Saturday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - sunday (object) REQUIRED
      desc: <p>Operating hours for Sunday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - public_holiday (object) REQUIRED
      desc: <p>Operating hours for public holiday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
- shop_collection_operating_hour (object) REQUIRED
  desc: <p>Details of Shop Collection Operating Hours : You can skip this parameter if you are not creating/updating Shop Collection Operating Hours or&nbsp;i
    - monday (object) REQUIRED
      desc: <p>Operating hours for Monday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - tuesday (object) REQUIRED
      desc: <p>Operating hours for Tuesday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - wednesday (object) REQUIRED
      desc: <p>Operating hours for Wednesday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - thursday (object) REQUIRED
      desc: <p>Operating hours for Thursday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - friday (object) REQUIRED
      desc: <p>Operating hours for Friday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - saturday (object) REQUIRED
      desc: <p>Operating hours for Saturday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - sunday (object) REQUIRED
      desc: <p>Operating hours for Sunday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 
    - public_holiday (object) REQUIRED
      desc: <p>Operating hours for Public Holiday: You can skip this information if you want to mark the day as closed.</p>
        - start_time (string) REQUIRED
          sample: 09:00
          desc: <p>Start time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p>
        - end_time (string) REQUIRED
          sample: 18:30
          desc: <p>End time for operating hours on that day:</p><p>The time should be in the format XX:YY, where YY is either 00 or 30.</p><p><br /></p><p>Except for 

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  result_list (object): 
    regular_operating_hour (object): <p>The result of create/update regular_operating_hour.&nbsp;</p>
      status (string): <p>The system will return "Failed" if there are any validation errors. Otherwise, it will return a blank response.</p>
      fail_message (string): <p>Fail reason</p>
    special_operating_hour (object): <p>The result of create/update speicial_operating_hour.</p>
      status (string): <p>The system will return "Failed" if there are any validation errors. Otherwise, it will return a blank response.</p>
      fail_message (string): <p>Fail reason</p>
    instant_operating_hour (object): <p>The result of create/update instant_operating_hour.</p>
      status (string): <p>The system will return "Failed" if there are any validation errors. Otherwise, it will return a blank response.</p>
      fail_message (string): <p>Fail reason</p>
    shop_collection_operating_hour (object): <p>The result of create/update shop_collection_operating_hour.</p>
      status (string): <p>The system will return "Failed" if there are any validation errors. Otherwise, it will return a blank response.</p>
      fail_message (string): <p>Fail reason</p>

## Response Sample

```json
{
	"error": "error_auth",
	"message": "Invalid access_token.",
	"request_id": "3dad66f43b8447d282ae6da36626c6b7",
	"response": {
		"result_list": {
			"regular_operating_hour": {
				"status": "Success",
				"fail_message": "-"
			},
			"special_operating_hour": {
				"status": "Success",
				"fail_message": "-"
			},
			"instant_operating_hour": {
				"status": "Success",
				"fail_message": "-"
			},
			"shop_collection_operating_hour": {
				"status": "Success",
				"fail_message": "-"
			}
		}
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/update_operating_hours?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"instant_operating_hour\": {
      \"friday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"monday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"public_holiday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"saturday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"sunday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"thrusday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"tuesday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"wednesday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      }
   },
   \"regular_operating_hour\": {
      \"friday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"monday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"public_holiday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"saturday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"sunday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"thursday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"tuesday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"wednesday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      }
   },
   \"shop_collection_operating_hour\": {
      \"friday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"monday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"public_holiday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"saturday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"sunday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"thursday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"tuesday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      },
      \"wednesday\": {
         \"end_time\": \"18:30\",
         \"start_time\": \"09:00\"
      }
   },
   \"special_operating_hour\": {
      \"end_date\": \"2025-03-05\",
      \"name\": \"3.3 Campaign\",
      \"operating_hours\": [
         {
            \"date\": \"2025-03-03\",
            \"enable\": true,
            \"end_time\": \"23:30\",
            \"start_time\": \"00:00\"
         }
      ],
      \"start_date\": \"2025-03-03\"
   }
}")
.asString();
```
