// Generates src/test/java/.../ads/AdsFixtures.java from the fetched doc JSONs.
// response_sample is double-encoded: JSON.parse(raw) -> [{type:"JSON", value:"<json>"}]
const fs = require('fs');
const path = require('path');

const DIR = __dirname;
const OUT = path.resolve(DIR, '../../..', 'src/test/java/io/github/liroxlabs/shopee/api/ads/AdsFixtures.java');
const REQ_ID = '98eae35efff24dd0974c21a847127184';

// Endpoint suffix (from api_name) -> constant base name
const ENDS = [
  'check_create_gms_product_campaign_eligibility',
  'create_gms_product_campaign',
  'create_manual_product_ads',
  'edit_gms_item_product_campaign',
  'edit_gms_product_campaign',
  'edit_manual_product_ad_keywords',
  'edit_manual_product_ads',
  'get_ads_f\u00e1cil_shop_rate',
  'get_all_cpc_ads_daily_performance',
  'get_all_cpc_ads_hourly_performance',
  'get_create_product_ad_budget_suggestion',
  'get_gms_campaign_performance',
  'get_gms_item_performance',
  'get_product_campaign_daily_performance',
  'get_product_campaign_hourly_performance',
  'get_product_level_campaign_id_list',
  'get_product_level_campaign_setting_info',
  'get_product_recommended_roi_target',
  'get_recommended_item_list',
  'get_recommended_keyword_list',
  'get_shop_toggle_info',
  'get_total_balance',
  'list_gms_user_deleted_item',
];

// Endpoints whose doc sample is a placeholder / empty: supply a realistic
// sample matching the documented response fields.
const OVERRIDE = {
  'get_ads_f\u00e1cil_shop_rate':
    '{\n    "rate": 5.5,\n    "update_at": 1689052069\n}',
};

function javaEscape(s) {
  return s.replace(/\\/g, '\\\\').replace(/"/g, '\\"')
          .replace(/\n/g, '\\n').replace(/\t/g, '\\t').replace(/\r/g, '\\r');
}

function constName(suffix) {
  return suffix.replace(/[\u00e1\u00e9]/g, 'a').toUpperCase() + '_OK';
}

const lines = [];
lines.push('package io.github.liroxlabs.shopee.api.ads;');
lines.push('');
lines.push('/**');
lines.push(' * Canned response fixtures for the Ads module tests. Each');
lines.push(' * constant is the official doc sample (response_sample[0]) of');
lines.push(' * the matching endpoint; doc placeholder envelopes ("-" or');
lines.push(' * description text) were normalized to the empty success');
lines.push(' * envelope, all payload values kept verbatim.');
lines.push(' */');
lines.push('public final class AdsFixtures {');
lines.push('');
lines.push('    private AdsFixtures() {');
lines.push('    }');
lines.push('');

let count = 0;
for (const suffix of ENDS) {
  let raw;
  if (OVERRIDE[suffix]) {
    raw = OVERRIDE[suffix];
  } else {
    const file = path.join(DIR, suffix + '.json');
    const j = JSON.parse(fs.readFileSync(file, 'utf8'));
    const arr = JSON.parse(j.response_sample);
    raw = arr[0].value;
    // string-level envelope placeholder normalization
    raw = raw
      .replace(/"error":\s*"-"/g, '"error":""')
      .replace(/"message":\s*"-"/g, '"message":""')
      .replace(/"warning":\s*"-"/g, '"warning":""')
      .replace(/"request_id":\s*"-"/g, '"request_id":"' + REQ_ID + '"');
  }
  const obj = JSON.parse(raw);
  // top-level envelope normalization (description-text envelopes such as
  // list_gms_user_deleted_item, or "-" placeholders)
  if (obj && typeof obj === 'object' && !Array.isArray(obj)) {
    if (Object.prototype.hasOwnProperty.call(obj, 'error')) obj.error = '';
    if (Object.prototype.hasOwnProperty.call(obj, 'message')) obj.message = '';
    if (Object.prototype.hasOwnProperty.call(obj, 'warning')) obj.warning = '';
    if (Object.prototype.hasOwnProperty.call(obj, 'request_id')) obj.request_id = REQ_ID;
  }
  const pretty = JSON.stringify(obj, null, 4);
  lines.push('    public static final String ' + constName(suffix) + ' =');
  lines.push('            "' + javaEscape(pretty) + '";');
  lines.push('');
  count++;
}

lines.push('}');
lines.push('');
fs.mkdirSync(path.dirname(OUT), { recursive: true });
fs.writeFileSync(OUT, lines.join('\n'), 'utf8');
console.log('wrote', OUT, 'with', count, 'fixtures');