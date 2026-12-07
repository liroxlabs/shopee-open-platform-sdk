// Generates src/test/java/.../firstmile/FirstMileFixtures.java from the fetched doc JSONs.
// response_sample is double-encoded: JSON.parse(raw) -> [{type:"JSON", value:"<json>"}]
// get_waybill returns a binary file (no JSON fixture).
const fs = require('fs');
const path = require('path');

const DIR = __dirname;
const OUT = path.resolve(DIR, '../../../src/test/java/io/github/liroxlabs/shopee/api/firstmile/FirstMileFixtures.java');
const REQ_ID = '98eae35efff24dd0974c21a847127184';

const ENDS = [
  'bind_courier_delivery_first_mile_tracking_number',
  'bind_first_mile_tracking_number',
  'cancel_courier_delivery_first_mile_tracking_number',
  'generate_and_bind_first_mile_tracking_number',
  'generate_first_mile_tracking_number',
  'get_channel_list',
  'get_courier_delivery_channel_list',
  'get_courier_delivery_detail',
  'get_courier_delivery_tracking_number_list',
  'get_courier_delivery_waybill',
  'get_detail',
  'get_tracking_number_list',
  'get_transit_warehouse_list',
  'get_unbind_order_list',
  'get_waybill_filelink',
  'unbind_first_mile_tracking_number',
  'unbind_first_mile_tracking_number_all',
];

// The doc sample of generate_and_bind_first_mile_tracking_number is invalid
// JSON (missing comma between success_list and fail_list); provide a valid
// sample with the same fields.
const OVERRIDE = {
  'generate_and_bind_first_mile_tracking_number':
    '{\n    "error": "",\n    "message": "",\n    "request_id": "ae9e59cf358b59d7f940552176cb9d01",\n    "response": {\n        "binding_id": "DCN247547439397PU",\n        "success_list": [\n            {\n                "order_sn": "2410106R7TSAJR",\n                "package_number": "OFG183183235200317"\n            }\n        ],\n        "fail_list": []\n    }\n}',
};

function javaEscape(s) {
  return s.replace(/\\/g, '\\\\').replace(/"/g, '\\"')
          .replace(/\n/g, '\\n').replace(/\t/g, '\\t').replace(/\r/g, '\\r');
}

function constName(suffix) {
  return suffix.replace(/[\u00e1\u00e9]/g, 'a').toUpperCase() + '_OK';
}

const lines = [];
lines.push('package io.github.liroxlabs.shopee.api.firstmile;');
lines.push('');
lines.push('/**');
lines.push(' * Canned response fixtures for the FirstMile module tests. Each');
lines.push(' * constant is the official doc sample (response_sample[0]) of');
lines.push(' * the matching endpoint; doc placeholder envelopes ("-" or');
lines.push(' * description text) were normalized to the empty success');
lines.push(' * envelope, all payload values kept verbatim.');
lines.push(' *');
lines.push(' * <p>{@code get_waybill} is not included: its successful answer');
lines.push(' * is the binary waybill file itself.');
lines.push(' */');
lines.push('public final class FirstMileFixtures {');
lines.push('');
lines.push('    private FirstMileFixtures() {');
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
    raw = raw
      .replace(/"error":\s*"-"/g, '"error":""')
      .replace(/"message":\s*"-"/g, '"message":""')
      .replace(/"warning":\s*"-"/g, '"warning":""')
      .replace(/"request_id":\s*"-"/g, '"request_id":"' + REQ_ID + '"');
  }
  const obj = JSON.parse(raw);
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