# v2.video.get_user_demographics

method: GET  path: /api/v2/video/get_user_demographics

## Request Parameters


## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  age (object): <p>The age distribution of your viewers.</p><p><br /></p><p>Note: The type of age is a map. The key is an enumerated val
  gender (object): <p>The gender distribution of your viewers.</p><p><br /></p><p>Note: The type of gender is a map. The key is one of:&nbs
  location (object): <p>The geographic distribution of your viewers.&nbsp;</p><p><br /></p><p>Note: The type of location is a map. The key is
  identity (object): <p>The distribution of viewers based on whether they follow your Shopee Video profile.</p><p><br /></p><p>Note: The type
  activity (object): <p>The distribution of video views across different hours of the day.</p><p><br /></p><p>Note: The type of activity is a
  content (object): <p>The types of videos that your viewer is most interested in.<br /></p><p><br /></p><p>Note: The type of content is a m
  shopping (object): <p>The types of products that your viewers is most interested in.<br /></p><p><br /></p><p>Note: The type of shopping is

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "5a03a5f0-5283-48a2-8546-e1d4809046a3",
	"response": {
		"age": {
			"1": 450,
			"2": 580
			"3": 558,
			"4": 530
		},
		"gender": {
			"Male": 635,
			"Female": 1483
		},
		"identity": {
			"follow": 1694,
			"unfollow": 424
		},
		"location": {
			"KOTA JAKARTA SELATAN": 1270,
			"KAB. BADUNG": 848
		},
		"activity": {
			"0": 56,
			"1": 35,
			"2": 24,
			"3": 16,
			"4": 11,
			"5": 21,
			"6": 32,
			"7": 48,
			"8": 59,
			"9": 70,
			"10": 85,
			"11": 35,
			"12": 25,
			"13": 85,
			"14": 28,
			"15": 61,
			"16": 90,
			"17": 89,
			"18": 261,
			"19": 250,
			"20": 228,
			"21": 154,
			"22": 166,
			"23": 189
		},
		"content": {
			"Beauty & Fashion": 728,
			"Travel": 519,
			"Auto & Vehicle": 353,
			"Entertainment": 194,
			"Technology": 163,
			"Comedy & Acting": 88,
			"Food & Drink": 73
		},
		"shopping": {
			"Beauty": 768,
			"Home & Living": 549
			"Women Clothes": 373,
			"Muslim Fashion": 154,
			"Mom & Baby": 133,
			"Health": 78,
			"Mobile & Gadgets": 63
		}
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/video/get_user_demographics?access_token=access_token&partner_id=partner_id&sign=sign&timestamp=timestamp&user_id=user_id")
.asString();
```
