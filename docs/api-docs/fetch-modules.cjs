// Fetch official doc JSONs (read-only spec content, no credentials) for
// Product / Shop / Voucher / Chat modules into docs/api-docs/<module>/.
const https = require('https');
const fs = require('fs');
const path = require('path');

const BASE = 'https://open.shopee.com/opservice/api/v1/doc/api/?';
const Q = 'SPC_CDS=74dc7368-16d8-4d12-962d-628e0d16f846&SPC_CDS_VER=2&version=2&api_name=';

const modules = {
  product: [
    'get_category', 'get_attribute_tree', 'get_brand_list', 'get_item_limit',
    'get_item_list', 'get_item_base_info', 'get_item_extra_info', 'add_item',
    'update_item', 'delete_item', 'init_tier_variation', 'update_tier_variation',
    'get_model_list', 'add_model', 'update_model', 'delete_model', 'unlist_item',
    'update_price', 'update_stock', 'boost_item', 'get_boosted_list',
    'get_item_promotion', 'update_sip_item_price', 'search_item', 'get_comment',
    'reply_comment', 'category_recommend', 'register_brand', 'get_recommend_attribute',
    'get_weight_recommendation', 'get_size_chart_list', 'get_size_chart_detail',
    'get_item_violation_info', 'get_variations', 'get_all_vehicle_list',
    'get_vehicle_list_by_compatibility_detail', 'get_item_content_diagnosis_result',
    'get_item_list_by_content_diagnosis', 'get_kit_item_limit', 'add_kit_item',
    'update_kit_item', 'get_kit_item_info', 'get_aitem_by_pitem_id',
    'search_attribute_value_list', 'get_main_item_list', 'get_direct_item_list',
    'get_direct_shop_recommended_price', 'get_product_certification_rule',
    'publish_item_to_outlet_shop', 'get_mart_item_mapping_by_id',
    'search_unpackaged_model_list', 'generate_kit_image',
    'get_mart_item_by_outlet_item_id', 'batch_update_outlet_price',
    'batch_update_outlet_stock', 'get_batch_task_result', 'batch_add_item',
    'batch_publish_item_to_outlet_shop', 'get_item_tenure_info',
    'set_item_tenure_info', 'get_ssp_detail', 'get_ssp_recommendation',
    'search_ssp_list', 'link_item_to_ssp', 'unlink_item_from_ssp',
  ],
  shop: [
    'get_shop_info', 'get_profile', 'update_profile', 'get_warehouse_detail',
    'get_shop_notification', 'get_authorised_reseller_brand',
    'get_br_shop_onboarding_info', 'get_shop_holiday_mode', 'set_shop_holiday_mode',
  ],
  voucher: [
    'add_voucher', 'delete_voucher', 'end_voucher', 'update_voucher',
    'get_voucher', 'get_voucher_list',
  ],
  chat: [
    'get_message', 'send_message', 'get_conversation_list', 'get_one_conversation',
    'delete_conversation', 'get_unread_conversation_count', 'pin_conversation',
    'unpin_conversation', 'read_conversation', 'unread_conversation',
    'upload_image', 'send_autoreply_message', 'mute_conversation',
    'unmute_conversation', 'delete_message', 'upload_video',
    'get_video_upload_result', 'get_csat_msg_details',
  ],
};

function fetchJson(url) {
  return new Promise((resolve, reject) => {
    https.get(url, res => {
      if (res.statusCode >= 300 && res.statusCode < 400 && res.headers.location) {
        res.resume();
        return resolve(fetchJson(res.headers.location));
      }
      let buf = '';
      res.setEncoding('utf8');
      res.on('data', d => buf += d);
      res.on('end', () => resolve({ status: res.statusCode, body: buf }));
    }).on('error', reject);
  });
}

const sleep = ms => new Promise(r => setTimeout(r, ms));

(async () => {
  const summary = [];
  for (const [mod, names] of Object.entries(modules)) {
    const dir = path.join('docs', 'api-docs', mod);
    fs.mkdirSync(dir, { recursive: true });
    for (const n of names) {
      const api = `v2.${mod === 'chat' ? 'sellerchat' : mod}.${n}`;
      const file = path.join(dir, n + '.json');
      try {
        // retry transient 404s / 5xx (the endpoint rate-limits sometimes)
        let data = null;
        for (let attempt = 1; attempt <= 4; attempt++) {
          const { status, body } = await fetchJson(BASE + Q + encodeURIComponent(api));
          if (status === 200) {
            try {
              const parsed = JSON.parse(body);
              if (parsed.api_name && String(parsed.api_name).trim() === api) { data = parsed; fs.writeFileSync(file, body); break; }
            } catch (e) { /* retry */ }
          }
          await sleep(800 * attempt);
        }
        if (!data) throw new Error('failed after 4 attempts');
        // params may be a JSON string
        let params = data.params;
        if (typeof params === 'string') { try { params = JSON.parse(params); } catch (e) {} }
        const reqCount = params && params.request_params
          ? (Array.isArray(params.request_params) ? params.request_params.length : Object.keys(params.request_params).length)
          : 0;
        summary.push([api, 'http=200', 'method=' + data.method, 'reqParams=' + reqCount, fs.statSync(file).size + 'B']);
      } catch (e) {
        summary.push([api, 'ERROR ' + e.message]);
      }
      await sleep(300);
    }
  }
  console.log('api | meta');
  for (const row of summary) console.log(row.join(' | '));
  const ok = summary.filter(r => r[1].startsWith('http=200')).length;
  console.log(`\nOK: ${ok}/${summary.length}`);
})();