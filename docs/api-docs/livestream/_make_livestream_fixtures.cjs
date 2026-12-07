// Generates src/test/java/.../livestream/LivestreamFixtures.java from the fetched doc JSONs.
// response_sample is double-encoded: JSON.parse(raw) -> [{type:"JSON", value:"<json>"}]
const fs = require('fs');
const path = require('path');

const DIR = __dirname;
const OUT = path.resolve(DIR, '../../../src/test/java/io/github/liroxlabs/shopee/api/livestream/LivestreamFixtures.java');
const REQ_ID = '98eae35efff24dd0974c21a847127184';

const ENDS = [
  'add_item_list',
  'apply_item_set',
  'ban_user_comment',
  'create_session',
  'delete_item_list',
  'delete_show_item',
  'end_session',
  'get_item_count',
  'get_item_list',
  'get_item_set_item_list',
  'get_item_set_list',
  'get_latest_comment_list',
  'get_like_item_list',
  'get_recent_item_list',
  'get_session_detail',
  'get_session_item_metric',
  'get_session_metric',
  'get_show_item',
  'post_comment',
  'start_session',
  'unban_user_comment',
  'update_item_list',
  'update_session',
  'update_show_item',
  'upload_image',
];

const OVERRIDE = {};

function javaEscape(s) {
  return s.replace(/\\/g, '\\\\').replace(/"/g, '\\"')
          .replace(/\n/g, '\\n').replace(/\t/g, '\\t').replace(/\r/g, '\\r');
}

function constName(suffix) {
  return suffix.replace(/[\u00e1\u00e9]/g, 'a').toUpperCase() + '_OK';
}

const lines = [];
lines.push('package io.github.liroxlabs.shopee.api.livestream;');
lines.push('');
lines.push('/**');
lines.push(' * Canned response fixtures for the Livestream module tests. Each');
lines.push(' * constant is the official doc sample (response_sample[0]) of');
lines.push(' * the matching endpoint; doc placeholder envelopes ("-" or');
lines.push(' * description text) were normalized to the empty success');
lines.push(' * envelope, all payload values kept verbatim.');
lines.push(' */');
lines.push('public final class LivestreamFixtures {');
lines.push('');
lines.push('    private LivestreamFixtures() {');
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