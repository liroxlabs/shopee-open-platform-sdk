# v2.logistics.update_self_collection_order_logistics

method: POST  path: /api/v2/logistics/update_self_collection_order_logistics

## Request Parameters

- package_number (string) REQUIRED
  sample: OFG211171863281841
  desc: <p>Shopee's unique identifier for the package under an order.</p>
- self_collection_logistics_action (string) REQUIRED
  sample: order_collected
  desc: <p>Order logistics action. available values:</p><p>- ready_for_collection</p><p>- order_collected</p>
- epoc_image_list (string[]) REQUIRED
  sample: ["id-11134284-7r98o-mef6xcoiw1nt15"]
  desc: <p>List of image_id for the proof that buyer already collected the order at the store.&nbsp;</p><p>Required when self_collection_logistics_action is o
- pin (string) REQUIRED
  sample: 123456
  desc: <p>PIN code required for prescription orders when buyer collects at your shop.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>

## Response Sample

```json
{
	"error": "logistics.not_available_for_self_collection",
	"message": "Buyer self collection unavailable for this order",
	"request_id": "3dad66f43b8447d282ae6da36626c6b7"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/update_self_collection_order_logistics?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"epoc_image_list\": [
      \"id-11134284-7r98o-mef6xcoiw1nt15\"
   ],
   \"package_number\": \"OFG211171863281841\",
   \"pin\": \"123456\",
   \"self_collection_logistics_action\": \"order_collected\"
}")
.asString();
```
