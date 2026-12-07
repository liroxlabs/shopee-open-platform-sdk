# v2.logistics.get_operating_hours

method: GET  path: /api/v2/logistics/get_operating_hours

## Request Parameters


## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
repsonse (object): 
  regular_operating_hour (object): <p>The details of Pickup Operating Hours/Preferred Pickup Hours</p>
    monday (object): <p>The Operating hours for Monday</p>
      start_time (string): <p>Start time for Monday</p>
      end_time (string): <p>End time for Monday</p>
    tuesday (object): <p>The Operating hours for Tuesday</p>
      start_time (string): <p>Start time for Tuesday</p>
      end_time (string): <p>End time for Tuesday</p>
    wednesday (object): <p>The Operating hours for Wednesday</p>
      start_time (string): <p>Start time for Wednesday</p>
      end_time (string): <p>End time for Wednesday</p>
    thursday (object): <p>The Operating hours for Thursday</p>
      start_time (string): <p>Start time for Thursday</p>
      end_time (string): <p>End time for Thursday</p>
    friday (object): <p>The Operating hours for&nbsp;Friday</p>
      start_time (string): <p>Start time for Friday</p>
      end_time (string): <p>End time for Friday</p>
    saturday (object): <p>The Operating hours for&nbsp;<span style="font-size:14px;">Saturday</span></p>
      start_time (string): <p>Start time for Saturday</p>
      end_time (string): <p>End time for Saturday</p>
    sunday (object): <p>The Operating hours for&nbsp;Sunday</p>
      start_time (string): <p>Start time for Sunday</p>
      end_time (string): <p>End time for Sunday</p>
    public_holiday (object): <p>The Operating hours for&nbsp;Public Holiday</p>
      start_time (string): <p>Start time for Public Holiday</p>
      end_time (string): <p>End time for Public Holiday</p>
  instant_operating_hour (object): <p>The details of Instant Operating Hours</p>
    monday (object): <p>The Operating hours for Monday</p>
      start_time (string): <p>Start time for Monday</p>
      end_time (string): <p>End time for Monday</p>
    tuesday (object): <p>The Operating hours for Tuesday</p>
      start_time (string): <p>Start time for Tuesday</p>
      end_time (string): <p>End time for Tuesday</p>
    wednesday (object): <p>The Operating hours for Wednesday</p>
      start_time (string): <p>Start time for Wednesday</p>
      end_time (string): <p>End time for Wednesday</p>
    thursday (object): <p>The Operating hours for Thursday</p>
      start_time (string): <p>Start time for Thursday</p>
      end_time (string): <p>End time for Thursday</p>
    friday (object): <p>The Operating hours for&nbsp;Friday</p>
      start_time (string): <p>Start time for Friday</p>
      end_time (string): <p>End time for Friday</p>
    saturday (object): <p>The Operating hours for&nbsp;Saturday</p>
      start_time (string): <p>Start time for Saturday</p>
      end_time (string): <p>End time for Saturday</p>
    sunday (object): <p>The Operating hours for&nbsp;Sunday</p>
      start_time (string): <p>Start time for Sunday</p>
      end_time (string): <p>End time for Sunday</p>
    public_holiday (object): <p>The Operating hours for&nbsp;Public Holiday</p>
      start_time (string): <p>Start time for Public Holiday</p>
      end_time (string): <p>End time for Public Holiday</p>
  special_operating_hour (object): <p>The details of Special Operating Hours</p><p>&lt;path&gt;&lt;/path&gt;<br /></p>
    name (string): <p>The name of Special Operating Hours</p>
    start_date (string): <p>The start date of special operating hours</p>
    end_date (string): <p>The end date of special operating hours</p>
    operating_hours (object[]): 
      date (string): <p>Date: it should include all date from start_date until end_date</p>
      start_time (string): <p>Start time for that date</p><p>&lt;path&gt;&lt;/path&gt;<br /></p>
      end_time (string): <p>End time for that date</p>
      enable (boolean): <p>True: If it is open on that date.</p><p>False: If it is closed on that date.</p>
  shop_collection_operating_hour (object): <p>The details of Shop Collection Operating Hours</p>
    monday (object): <p>The Operating hours for Monday</p>
      start_time (string): <p>Start time for Monday</p>
      end_time (string): <p>End time for Monday</p>
    tuesday (object): <p>The Operating hours for Tuesday</p>
      start_time (string): <p>Start time for Tuesday</p>
      end_time (string): <p>End time for Tuesday</p>
    wednesday (object): <p>The Operating hours for Wednesday</p>
      start_time (string): <p>Start time for Wednesday</p>
      end_time (string): <p>End time for Wednesday</p>
    thursday (object): <p>The Operating hours for Thursday</p>
      start_time (string): <p>Start time for Thursday</p>
      end_time (string): <p>End time for Thursday</p>
    friday (object): <p>The Operating hours for Friday</p>
      start_time (string): <p>Start time for Friday</p>
      end_time (string): <p>End time for Friday</p>
    saturday (object): <p>The Operating hours for Saturday</p>
      start_time (string): <p>Start time for Saturday</p>
      end_time (string): <p>End time for Saturday</p>
    sunday (object): <p>The Operating hours for Sunday</p>
      start_time (string): <p>Start time for Sunday</p>
      end_time (string): <p>End time for Sunday</p>
    public_holiday (object): <p>The Operating hours for Public Holiday</p>
      start_time (string): <p>Start time for Public Holiday</p>
      end_time (string): <p>End time for Public Holiday</p>
  instant_order_cutoff_time_buffer_list (object[]): 
    id (string): <p>Unique identifier for a buffer group.&nbsp;</p>
    display_name (string): <p>Display name for a buffer group.&nbsp;</p>
    buffer (int64): <p>Cutoff time, in minutes before the end of the shop's instant operating hour, after which new orders are no longer ful

## Response Sample

```json
{
	"request_id": "3dad66f43b8447d282ae6da36626c6b7",
	"error": "error_auth",
	"message": "Invalid access_token.",
	"repsonse": {
		"regular_operating_hour": {
			"monday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"tuesday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"wednesday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"thursday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"friday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"saturday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"sunday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"public_holiday": {
				"start_time": "09:00",
				"end_time": "18:30"
			}
		},
		"instant_operating_hour": {
			"monday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"tuesday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"wednesday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"thursday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"friday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"saturday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"sunday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"public_holiday": {
				"start_time": "09:00",
				"end_time": "18:30"
			}
		},
		"special_operating_hour": {
			"name": "9.9 Campaign",
			"start_date": "YYYY-MM-DD",
			"end_date": "YYYY-MM-DD",
			"operating_hours": [
				{
					"date": "YYYY-MM-DD",
					"start_time": "09:00",
					"end_time": "18:30",
					"enable": false
				}
			]
		},
		"shop_collection_operating_hour": {
			"monday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"tuesday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"wednesday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"thursday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"friday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"saturday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"sunday": {
				"start_time": "09:00",
				"end_time": "18:30"
			},
			"public_holiday": {
				"start_time": "09:00",
				"end_time": "18:30"
			}
		},
		"instant_order_cutoff_time_buffer_list": [
			{
				"id": "instant_prio",
				"display_name": "Instant Prio",
				"buffer": 60
			},
			{
				"id": "instant",
				"display_name": "Instant",
				"buffer": 180
			}
		]
	}
}

```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/logistics/get_operating_hours?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
