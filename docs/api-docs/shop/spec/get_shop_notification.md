# v2.shop.get_shop_notification

method: GET  path: /api/v2/shop/get_shop_notification

## Request Parameters

- cursor (int) REQUIRED
  sample: 1
  desc: <p>The last notification_id returned on the page. When using the cursor, notifications will start with the one following this cursor notification. If 
- page_size (int) REQUIRED
  sample: 1
  desc: <p>Default 10; maximum 50</p>

## Response Parameters

cursor (int): <p>Last notification_id returned in the page</p>
data (object): 
  create_time (int): <p>the notification create time</p>
  content (string): <p>The content of the notification</p>
  title (string): <p>The content of the notification<br /></p>
  url (string): <p>Some notification may be attached with URL, it will redirect to seller center</p>

## Response Sample

```json
{
	"cursor": 0,
	"data": {
		"create_time": 0,
		"content": "-",
		"title": "-",
		"url": "-"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://open.admin.test.shopee.io/api/v2/shop/get_shop_notification?access_token=access_token&cursor=1&page_size=1&partner_id=1&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
