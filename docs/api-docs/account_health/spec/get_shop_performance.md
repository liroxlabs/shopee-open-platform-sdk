# v2.account_health.get_shop_performance

method: GET  path: /api/v2/account_health/get_shop_performance

## Request Parameters


## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  overall_performance (object): 
    rating (int32): <p>Overall Performance:&nbsp;</p><p>Poor = 1<br /></p><p>ImprovementNeeded = 2<br /></p><p>Good = 3<br /></p><p>Excellen
    fulfillment_failed (int32): <p>The number of metrics that did not meet target under Fulfillment Performance type.</p>
    listing_failed (int32): <p>The number of metrics that did not meet target under Listing Performance type.<br /></p>
    custom_service_failed (int32): <p>The number of metrics that did not meet target under Customer Service Performance type.</p>
  metric_list (object[]): 
    metric_type (int32): <p>Type of metric:&nbsp;</p><p>Fulfillment Performance = 1</p><p>Listing Performance = 2</p><p>Customer Service Performa
    metric_id (int64): <p>ID of metric.</p><p>If metric_id &lt; 0, it means that this is not a real metric, but a group of metrics.</p><p><br /
    parent_metric_id (int64): <p>ID of parent metric.<br /></p>
    metric_name (string): <p>Default name of metric.</p>
    current_period (float): <p>The performance of the metric at current period.</p>
    last_period (float): <p>The performance of the metric at last period.<br /></p>
    unit (int32): <p>Unit of metric:&nbsp;</p><p>Number = 1</p><p>Percentage = 2</p><p>Second = 3</p><p>Day = 4</p><p>Hour = 5</p>
    target (object): 
      value (float): <p>Value of target.</p>
      comparator (string): <p>Comparator of target: &lt;, &lt;=, &gt;, &gt;=, =</p>
    exemption_end_date (string): <p>(Only for whitelist TW sellers) The exemption_end_date value will not be empty if ALL conditions are met:&nbsp;</p><p

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "086b7ce7cece47d2217cb4ffa0bd9f41",
    "response": {
        "metric_list": [
            {
                "current_period": null,
                "last_period": null,
                "metric_id": 3,
                "metric_name": "non_fulfillment_rate",
                "metric_type": 1,
                "parent_metric_id": 0,
                "target": {
                    "comparator": "<",
                    "value": 10
                },
                "unit": 2
            },
            {
                "current_period": null,
                "last_period": null,
                "metric_id": 42,
                "metric_name": "cancellation_rate",
                "metric_type": 1,
                "parent_metric_id": 3,
                "target": {
                    "comparator": "<",
                    "value": 5
                },
                "unit": 2
            },
            {
                "current_period": null,
                "last_period": null,
                "metric_id": 43,
                "metric_name": "return_refund_rate",
                "metric_type": 1,
                "parent_metric_id": 3,
                "target": {
                    "comparator": "<",
                    "value": 5
                },
                "unit": 2
            },
            {
                "current_period": null,
                "last_period": null,
                "metric_id": 1,
                "metric_name": "late_shipment_rate",
                "metric_type": 1,
                "parent_metric_id": 0,
                "target": {
                    "comparator": "<",
                    "value": 10
                },
                "unit": 2
            },
            {
                "current_period": null,
                "last_period": null,
                "metric_id": 4,
                "metric_name": "preparation_time",
                "metric_type": 1,
                "parent_metric_id": 0,
                "target": {
                    "comparator": "<",
                    "value": 2
                },
                "unit": 4
            },
            {
                "current_period": null,
                "last_period": null,
                "metric_id": 25,
                "metric_name": "same_day_handover_rate",
                "metric_type": 1,
                "parent_metric_id": 0,
                "target": {
                    "comparator": ">=",
                    "value": 60
                },
                "unit": 2
            },
            {
                "current_period": 0,
                "last_period": 0,
                "metric_id": 52,
                "metric_name": "severe_listing_violations",
                "metric_type": 2,
                "parent_metric_id": 0,
                "target": {
                    "comparator": "<=",
                    "value": 0
                },
                "unit": 1
            },
            {
                "current_period": 0,
                "last_period": 0,
                "metric_id": 56,
                "metric_name": "spam_listings",
                "metric_type": 2,
                "parent_metric_id": 52,
                "target": {
                    "comparator": "<=",
                    "value": 0
                },
                "unit": 1
            },
            {
                "current_period": 0,
                "last_period": 0,
                "metric_id": 55,
                "metric_name": "counterfeit_ip_infringement",
                "metric_type": 2,
                "parent_metric_id": 52,
                "target": {
                    "comparator": "<=",
                    "value": 0
                },
                "unit": 1
            },
            {
                "current_period": 0,
                "last_period": 0,
                "metric_id": 54,
                "metric_name": "prohibited_listings",
                "metric_type": 2,
                "parent_metric_id": 52,
                "target": {
                    "comparator": "<=",
                    "value": 0
                },
                "unit": 1
            },
            {
                "current_period": 0,
                "last_period": 0,
                "metric_id": 12,
                "metric_name": "pre_order_listing_rate",
                "metric_type": 2,
                "parent_metric_id": 0,
                "target": {
                    "comparator": "<=",
                    "value": 5
                },
                "unit": 2
            },
            {
                "current_period": 0,
                "last_period": 0,
                "metric_id": 15,
                "metric_name": "the_amount_of_pre_order_listing",
                "metric_type": 2,
                "parent_metric_id": 12,
                "target": {
                    "comparator": "<",
                    "value": 6
                },
                "unit": 1
            },
            {
                "current_period": 0,
                "last_period": 0,
                "metric_id": 53,
                "metric_name": "other_listing_violations",
                "metric_type": 2,
                "parent_metric_id": 0,
                "target": {
                    "comparator": "<=",
                    "value": 0
                },
                "unit": 1
            },
            {
                "current_period": 57,
                "last_period": 57,
                "metric_id": 11,
                "metric_name": "response_rate",
                "metric_type": 3,
                "parent_metric_id": 0,
                "target": {
                    "comparator": ">=",
                    "value": 70
                },
                "unit": 2
            },
            {
                "current_period": null,
                "last_period": null,
                "metric_id": 21,
                "metric_name": "response_time",
                "metric_type": 3,
                "parent_metric_id": 0,
                "target": {
                    "comparator": "<",
                    "value": 1
                },
                "unit": 4
            },
            {
                "current_period": null,
                "last_period": null,
                "metric_id": 22,
                "metric_name": "shop_rating",
                "metric_type": 3,
                "parent_metric_id": 0,
                "target": {
                    "comparator": ">=",
                    "value": 4.5
                },
                "unit": 1
            }
        ],
        "overall_performance": {
            "custom_service_failed": 1,
            "fulfillment_failed": 0,
            "listing_failed": 0,
            "rating": 3
        }
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/account_health/get_shop_performance?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
