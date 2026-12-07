// Generates src/test/java/.../publicapi/PublicFixtures.java from the
// fetched doc JSONs.
const fs = require('fs');
const path = require('path');

const DIR = __dirname;
const OUT = path.resolve(DIR, '../../../src/test/java/io/github/liroxlabs/shopee/api/publicapi/PublicFixtures.java');
const REQ_ID = '98eae35efff24dd0974c21a847127184';

const ENDS = [
  'get_access_token',
  'get_merchants_by_partner',
  'get_shops_by_partner',
  'get_token_by_resend_code',
  'get_shopee_ip_ranges',
  'refresh_access_token',
];

// The doc sample of get_access_token is invalid JSON (missing comma after
// "message"); provide the same values in valid JSON.
const OVERRIDE = {
  'get_access_token':
    '{\n    "error": "",\n    "message": "",\n    "request_id": "f2a678875e669fdbdb4cbc6a9a18b895",\n    "shop_id_list": [368765100, 368765098, 368765097],\n    "access_token": "6b5a46716e474d6f6e6e59777659459849",\n    "refresh_token": "4c7259534969484e71734d695a6e0d55",\n    "expire_in": 1767001812\n}',
};

function javaEscape(s) {
  return s.replace(/\\/g, '\\\\').replace(/"/g, '\\"')
          .replace(/\n/g, '\\n').replace(/\t/g, '\\t').replace(/\r/g, '\\r');
}

const lines = [];
lines.push('package io.github.liroxlabs.shopee.api.publicapi;');
lines.push('');
lines.push('/**');
lines.push(' * Canned response fixtures for the Public module tests.');
lines.push(' * Each constant is the official doc sample (response_sample[0])');
lines.push(' * of the matching endpoint; doc placeholder envelopes ("-")');
lines.push(' * were normalized to the empty success envelope, all payload');
lines.push(' * values kept verbatim. All public responses are flat (no');
lines.push(' * response wrapper).');
lines.push(' */');
lines.push('public final class PublicFixtures {');
lines.push('');
lines.push('    private PublicFixtures() {');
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
  lines.push('    public static final String ' + suffix.toUpperCase() + '_OK =');
  lines.push('            "' + javaEscape(pretty) + '";');
  lines.push('');
  count++;
}

lines.push('}');
lines.push('');
fs.mkdirSync(path.dirname(OUT), { recursive: true });
fs.writeFileSync(OUT, lines.join('\n'), 'utf8');
console.log('wrote', OUT, 'with', count, 'fixtures');