# v2.video.get_video_detail_audience_distribution

method: GET  path: /api/v2/video/get_video_detail_audience_distribution

## Request Parameters

- post_id (string) REQUIRED
  sample: YwOo_gZqCACXbM0UAAAAAA==
  desc: <p>A unique identifier for Shopee videos.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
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
	"response": {
		"age": {
			"1": 1661565,
			"2": 1476662,
			"3": 515374,
			"4": 171766
		},
		"gender": {
			"male": 1350736,
			"female": 1299539,
			"predictedMale": 650656,
			"predictedFemale": 780550,
			"unknown": 249717
		},
		"location": {
			"KAB. MAGETAN": 9138,
			"KAB. SERDANG BEDAGAI": 4138,
			"KAB. ACEH TENGGARA": 592,
			"KAB. LUWU UTARA": 1450,
			"KAB. MAJENE": 872,
			"KAB. KLATEN": 17108,
			"KAB. MINAHASA TENGGARA": 274,
			"KOTA BATU": 4900,
			"KAB. MOJOKERTO": 20307,
			"KAB. TANJUNG JABUNG BARAT": 2277,
			"KOTA BLITAR": 3548,
			"KAB. KEPULAUAN ANAMBAS": 267,
			"KAB. SAROLANGUN": 1993,
			"KAB. KAYONG UTARA": 822
		},
		"activity": {
			"2": 1,
			"7": 1,
			"12": 1,
			"14": 1,
			"15": 1,
			"18": 2,
			"19": 1
		},
		"identity": {
			"0": 4331198
		},
		"content": {
			"Family & Relationships": 48005042,
			"Beauty & Fashion": 42070550,
			"Entertainment": 131205196,
			"Comedy & Acting": 114127400,
			"Society": 63745038,
			"Daily Life": 175538650
		},
		"shopping": {
			"Beauty": 259060,
			"Women Clothes": 141713,
			"Food & Beverages": 85413,
			"Health": 84079,
			"Baby & Kids Fashion": 82957,
			"Men Clothes": 81115,
			"Home & Living": 248660
		}
	},
	"request_id": "9bf7184d-3583-4047-ba0e-a8e7dcd6fbc1"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/video/get_video_detail_audience_distribution?access_token=access_token&partner_id=partner_id&post_id=YwOo_gZqCACXbM0UAAAAAA%3D%3D&sign=sign&timestamp=timestamp&user_id=user_id")
.asString();
```
