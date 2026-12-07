$ErrorActionPreference = 'Stop'
$p = 'docs/api-list.md'
$c = [IO.File]::ReadAllText($p)

$names = @(
  'reserved_stock_change_push', 'video_upload_push', 'brand_register_result',
  'violation_item_push', 'item_price_update_push', 'item_scheduled_publish_failed_push',
  'v2.ssp_update_push',
  'order_status_push', 'order_trackingno_push', 'shipping_document_status_push',
  'booking_status_push', 'booking_trackingno_push', 'booking_shipping_document_status_push',
  'package_fulfillment_status_push', 'courier_delivery_binding_status_push', 'package_info_push',
  'return_updates_push',
  'item_promotion_push', 'promotion_update_push',
  'shopee_updates', 'open_api_authorization_expiry', 'shop_authorization_push',
  'shop_authorization_canceled_push', 'shop_penalty_update_push', 'video_upload_result_push',
  'webchat_push',
  'inbound_status_push', 'supplier_create_product_push', 'supplier_prouduct_review_result_push',
  'purchase_order_Push',
  'fbs_sellable_stock', 'fbs_br_invoice_error_push', 'fbs_br_block_shop_push',
  'fbs_br_block_sku_push', 'fbs_br_invoice_issued_push'
)

$missed = @()
foreach ($n in $names) {
  $before = "- " + $n + ": "
  $after  = "- ✅ " + $n + ": "
  if ($c.Contains($before)) {
    $c = $c.Replace($before, $after)
  } else {
    $missed += $n
  }
}

$header = '## 推送机制列表'
$annotation = "## 推送机制列表`r`n`r`n> ✅ 全部 35 个 topic 已由 SDK **推送接收端**实现（`io.github.liroxlabs.shopee.api.push.inbound`：`PushVerifier` HMAC-SHA256 签名校验 + `PushEvent` 信封 + `PushTopic` 35 机制枚举 + `PushReceiver` 路由解析 + 35 个强类型 payload DTO）。`r`n> 推送方向为 Shopee → 你的回调 URL（POST + `Authorization` 头，签名 = HMAC-SHA256(partnerKey, url + ""|"" + 原始请求体)）；SDK 不监听端口，由宿主应用提供端点（约 5 行接线，见 README）。`r`n> 文档抓取快照：`docs/api-docs/push/`（35 个 topic 原始响应 + `_schema_dump.txt` 全字段清单）。"
if ($c.Contains($header)) {
  $c = $c.Replace($header, $annotation)
} else {
  $missed += '<header>'
}

[IO.File]::WriteAllText($p, $c)
$done = 0
foreach ($n in $names) { if ($c.Contains("- ✅ " + $n + ": ")) { $done++ } }
"marked=$done/35"
if ($missed.Count -gt 0) { "MISSED: " + ($missed -join ', ') }