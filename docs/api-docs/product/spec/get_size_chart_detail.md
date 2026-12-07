# v2.product.get_size_chart_detail

method: GET  path: /api/v2/product/get_size_chart_detail

## Request Parameters

- size_chart_id (int) REQUIRED
  sample: 700024639
  desc: <p>ID of new size chart<br /></p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
warning (string): <p>Warning message.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  size_chart_id (int): <p>ID of new size chart<br /></p>
  size_chart_name (string): <p>name of new size chart<br /></p>
  size_chart_table (object): <p>new size chart is a table format which include multiple columns. each column has column header (measurement) and mult
    column_list (object[]): <p>column list of new size chart table. it include one column (measurement) and multiple values (measurement value)<br /
      measurement (object): <p>this is the column header which means a kind of measurement<br /></p>
        input_type (string): <p>there are 3 kinds of measurement type: Single Dropdown, Input Single Number, Input Range Number.<br /></p>
        display_name (string): <p>name of column header (measurement)<br /></p>
        unit (string): <p>the unit of this size measurement.<br /></p>
      measurement_value_list (object[]): <p>the list of measurement value<br /></p>
        value (float): <p>if the input_type of measurement is single input number, measurement will have one value which is returned by this fi
        min_value (float): <p>if the input_type of measurement is input range number, measurement will be a range which is returned by 2 fields: mi
        max_value (float): <p>if the input_type of measurement is input range number, measurement will be a range which is returned by 2 fields: mi
        option (string): <p>if the input_type of measurement is single dropdown, measurement will have one value which is returned by this field.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "835424602d9bb0d8ea657fac2a35e020:020000ee07bc4e72:01000064d091d3e2",
    "response": {
        "size_chart_id": 700024639,
        "size_chart_name": "testtestt",
        "size_chart_table": {
            "column_list": [
                {
                    "measurement": {
                        "display_name": "test single input number",
                        "input_type": "Input Single Number",
                        "unit": "cm"
                    },
                    "measurement_value_list": [
                        {
                            "max_value": null,
                            "min_value": null,
                            "option": null,
                            "value": 1
                        },
                        {
                            "max_value": null,
                            "min_value": null,
                            "option": null,
                            "value": 2
                        },
                        {
                            "max_value": null,
                            "min_value": null,
                            "option": null,
                            "value": 3
                        }
                    ]
                },
                {
                    "measurement": {
                        "display_name": "susu_input_range_number_with_special_unit_kg",
                        "input_type": "Input Range Number",
                        "unit": "kg"
                    },
                    "measurement_value_list": [
                        {
                            "max_value": 13,
                            "min_value": 12,
                            "option": null,
                            "value": null
                        },
                        {
                            "max_value": 14,
                            "min_value": 13,
                            "option": null,
                            "value": null
                        },
                        {
                            "max_value": 16,
                            "min_value": 14,
                            "option": null,
                            "value": null
                        }
                    ]
                },
                {
                    "measurement": {
                        "display_name": "regional 001 dropdowm",
                        "input_type": "Single Dropdown",
                        "unit": "cm"
                    },
                    "measurement_value_list": [
                        {
                            "max_value": null,
                            "min_value": null,
                            "option": "01s",
                            "value": null
                        },
                        {
                            "max_value": null,
                            "min_value": null,
                            "option": "01m",
                            "value": null
                        },
                        {
                            "max_value": null,
                            "min_value": null,
                            "option": "01l",
                            "value": null
                        }
                    ]
                }
            ]
        }
    },
    "warning": ""
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://open.admin.uat.shopee.io/api/v2/product/get_size_chart_detail?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&size_chart_id=700024639&timestamp=timestamp")
.asString();
```
