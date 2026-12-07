// Generates src/test/java/.../followprize/FollowPrizeFixtures.java from the
// fetched doc JSONs.
const fs = require('fs');
const path = require('path');

const DIR = __dirname;
const OUT = path.resolve(DIR, '../../../src/test/java/io/github/liroxlabs/shopee/api/followprize/FollowPrizeFixtures.java');
const REQ_ID = '98eae35efff24dd0974c21a847127184';

const ENDS = [
  'add_follow_prize',
  'delete_follow_prize',
  'end_follow_prize',
  'get_follow_prize_detail',
  'get_follow_prize_list',
  'update_follow_prize',
];

function javaEscape(s) {
  return s.replace(/\\/g, '\\\\').replace(/"/g, '\\"')
          .replace(/\n/g, '\\n').replace(/\t/g, '\\t').replace(/\r/g, '\\r');
}

const lines = [];
lines.push('package io.github.liroxlabs.shopee.api.followprize;');
lines.push('');
lines.push('/**');
lines.push(' * Canned response fixtures for the FollowPrize module tests.');
lines.push(' * Each constant is the official doc sample (response_sample[0])');
lines.push(' * of the matching endpoint; doc placeholder envelopes ("-")');
lines.push(' * were normalized to the empty success envelope, all payload');
lines.push(' * values kept verbatim (including the campagin_id key typo of');
lines.push(' * the add endpoint).');
lines.push(' */');
lines.push('public final class FollowPrizeFixtures {');
lines.push('');
lines.push('    private FollowPrizeFixtures() {');
lines.push('    }');
lines.push('');

let count = 0;
for (const suffix of ENDS) {
  const file = path.join(DIR, suffix + '.json');
  const j = JSON.parse(fs.readFileSync(file, 'utf8'));
  const arr = JSON.parse(j.response_sample);
  let raw = arr[0].value;
  raw = raw
    .replace(/"error":\s*"-"/g, '"error":""')
    .replace(/"message":\s*"-"/g, '"message":""')
    .replace(/"warning":\s*"-"/g, '"warning":""')
    .replace(/"request_id":\s*"-"/g, '"request_id":"' + REQ_ID + '"');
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