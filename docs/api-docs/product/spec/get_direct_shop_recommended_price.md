# v2.product.get_direct_shop_recommended_price

method: GET  path: /api/v2/product/get_direct_shop_recommended_price

## Request Parameters

- main_item_id (int64) REQUIRED
  sample: 843997552
- direct_shop_regions (string[]) REQUIRED
  sample: ["SG"]
  desc: <p>Direct shop regions.</p>
- category_id (int64) REQUIRED
  sample: 1234
  desc: <pre>Main_item's category.</pre>
- model_list (object[]) REQUIRED
  desc: <p>Main model model info.</p>
    - model_id (int64) REQUIRED
      sample: 1234
      desc: <p>Id of main model.</p>
    - tier_index (int64[]) REQUIRED
      sample: [0,1]
      desc: <p>Tier index of main model. Index starts from 0.</p><p><br /></p>
    - input_price (int64) REQUIRED
      sample: 1000
    - weight (float) REQUIRED
      sample: 1.1
- enabled_channel_id_list (int64[]) REQUIRED
  sample: 28016
  desc: <p>direct shop enabled channel</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Indicate waring details if hit waring. Empty if no waring happened.</p>
request_id (string): <p>The identifier for an API request for error tracking</p>
response (object): 
  direct_item_price (object[]): 
    shop_id (int64): <p>Id of direct shop.</p>
    region (string): <p>Region of direct shop.</p>
    hidden_price (float): 
    item_model_price_list (object[]): 
      model_id (int64): <p>Id of main model.</p>
      tier_index (int64[]): <p>Tier index of main model. Index starts from 0.</p>
      price (float): 

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"warning": "-",
	"request_id": "7b9da0c6926642199c33ee9dd3a266f5",
	"response": {
		"direct_item_price": [
			{
				"shop_id": 224499453,
				"region": "SG",
				"hidden_price": 0.1,
				"item_model_price_list": [
					{
						"model_id": 1234,
						"tier_index": [
							0,
							1
						],
						"price": 1000.5
					}
				]
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/get_direct_shop_recommended_price?access_token=access_token&category_id=1234&direct_shop_regions=%5BSG%5D&enabled_channel_id_list=%5B28016%5D&main_item_id=843997552&model_list=%5Bmap%5Binput_price%3A1000+model_id%3A1234+tier_index%3A%5B0+1%5D+weight%3A1.1%5D%5D&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
