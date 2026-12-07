# v2.logistics.get_operating_hour_restrictions

method: GET  path: /api/v2/logistics/get_operating_hour_restrictions

## Request Parameters


## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  regular_operating_hour_restrictions (object): <p>The restrictions for Pickup Operating Hours / Preferred Pickup Hours</p>
    minimum_working_days_in_week (int64): <p>Minimum number of days the seller needs to designate as working days per week (including Monday to Sunday, but exclud
    working_day_config (object): <p>The restrictions specific to each day</p>
      monday (object): <p>The restrictions specific for Monday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      tuesday (object): <p>The restrictions specific for Tuesday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      wednesday (object): <p>The restrictions specific for Wednesday<br /></p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      thursday (object): <p>The restrictions specific for Thursday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      friday (object): <p>The restrictions specific for Friday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      saturday (object): <p>The restrictions specific for Saturday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      sunday (object): <p>The restrictions specific for Sunday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      public_holiday (object): <p>The restrictions specific for public holiday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
  instant_operating_hour_restrictions (object): <p>The restrictions for Instant Operating Hours</p>
    minimum_working_days_in_week (int64): <p>Minimum number of days the seller needs to designate as working days per week (including Monday to Sunday, but exclud
    working_day_config (object): <p>The restrictions specific to each day</p>
      monday (object): <p>The restrictions specific for Monday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      tuesday (object): <p>The restrictions specific for Tuesday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      wednesday (object): <p>The restrictions specific for Wednesday<br /></p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      thursday (object): <p>The restrictions specific for Thursday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      friday (object): <p>The restrictions specific for Friday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      saturday (object): <p>The restrictions specific for Saturday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      sunday (object): <p>The restrictions specific for Sunday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      public_holiday (object): <p>The restrictions specific for public holiday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
  special_operating_hour_restrictions (object): <p>The restrictions for Special Operating Hours</p>
    special_day (object): 
      mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
      minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
      minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
      maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
      minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
      maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
      operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
  shop_collection_operating_hour_restrictions (object): <p>The restrictions for Shop Collection Operating Hours</p>
    minimum_working_days_in_week (int64): <p>Minimum number of days the seller needs to designate as working days per week (including Monday to Sunday, but exclud
    working_day_config (object): <p>The restrictions specific to each day</p>
      monday (object): <p>The restrictions specific for Monday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      tuesday (object): <p>The restrictions specific for Tuesday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (string): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      wednesday (object): <p>The restrictions specific for Wednesday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      thursday (object): <p>The restrictions specific for Thursday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      friday (object): <p>The restrictions specific for Friday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      saturday (object): <p>The restrictions specific for Saturday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      sunday (object): <p>The restrictions specific for Sunday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;
      public_holiday (object): <p>The restrictions specific for Public Holiday</p>
        mandatory (boolean): <p>If the value is true, this day must be marked as open.</p>
        minimum_operating_hour (int64): <p>Minimum number of hours required for the seller to operate on that day.</p>
        minimum_start_time (string): <p>The start hour for that day should not be set earlier than this time.</p>
        maximum_start_time (string): <p>The start hour for that day should not be set later than this time.</p>
        minimum_end_time (string): <p>The end hour for that day should not be set earlier than this time.</p>
        maximum_end_time (string): <p>The end hour for that day should not be set later than this time.</p>
        operating_24_hour_toggle (boolean): <p>If the toggle value is true, the user can set the&nbsp;start_time&nbsp;to&nbsp;00:00&nbsp;and the&nbsp;end_time&nbsp;

## Response Sample

```json
{
	"error": "error_auth",
	"message": "Invalid access_token.",
	"request_id": "3dad66f43b8447d282ae6da36626c6b7",
	"response": {
		"regular_operating_hour_restrictions": {
			"minimum_working_days_in_week": 5,
			"working_day_config": {
				"monday": {
					"mandatory": true,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"tuesday": {
					"mandatory": true,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"wednesday": {
					"mandatory": true,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"thursday": {
					"mandatory": true,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"friday": {
					"mandatory": true,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"saturday": {
					"mandatory": false,
					"minimum_operating_hour": 0,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"sunday": {
					"mandatory": false,
					"minimum_operating_hour": 0,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"public_holiday": {
					"mandatory": false,
					"minimum_operating_hour": 0,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				}
			}
		},
		"instant_operating_hour_restrictions": {
			"minimum_working_days_in_week": 5,
			"working_day_config": {
				"monday": {
					"mandatory": true,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"tuesday": {
					"mandatory": true,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"wednesday": {
					"mandatory": true,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"thursday": {
					"mandatory": true,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"friday": {
					"mandatory": true,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"saturday": {
					"mandatory": false,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"sunday": {
					"mandatory": false,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"public_holiday": {
					"mandatory": false,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				}
			}
		},
		"special_operating_hour_restrictions": {
			"special_day": {
				"mandatory": false,
				"minimum_operating_hour": 6,
				"minimum_start_time": "07:00",
				"maximum_start_time": "10:00",
				"minimum_end_time": "16:00",
				"maximum_end_time": "21:00",
				"operating_24_hour_toggle": false
			}
		},
		"shop_collection_operating_hour_restrictions": {
			"minimum_working_days_in_week": 5,
			"working_day_config": {
				"monday": {
					"mandatory": true,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"tuesday": {
					"mandatory": true,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": "false"
				},
				"wednesday": {
					"mandatory": true,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"thursday": {
					"mandatory": true,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"friday": {
					"mandatory": true,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"saturday": {
					"mandatory": true,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"sunday": {
					"mandatory": true,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				},
				"public_holiday": {
					"mandatory": true,
					"minimum_operating_hour": 6,
					"minimum_start_time": "07:00",
					"maximum_start_time": "10:00",
					"minimum_end_time": "16:00",
					"maximum_end_time": "21:00",
					"operating_24_hour_toggle": false
				}
			}
		}
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/logistics/get_operating_hour_restrictions?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
