// Generates src/test/java/.../media/MediaFixtures.java from the fetched doc JSONs.
// response_sample is double-encoded: JSON.parse(raw) -> [{type:"JSON", value:"<json>"}]
const fs = require('fs');
const path = require('path');

const DIR = __dirname;
const OUT = path.resolve(DIR, '../../../src/test/java/io/github/liroxlabs/shopee/api/media/MediaFixtures.java');
const REQ_ID = '98eae35efff24dd0974c21a847127184';

const ENDS = [
  'cancel_video_upload',
  'complete_video_upload',
  'get_video_upload_result',
  'init_video_upload',
  'upload_image',
  'upload_video_part',
];

function javaEscape(s) {
  return s.replace(/\\/g, '\\\\').replace(/"/g, '\\"')
          .replace(/\n/g, '\\n').replace(/\t/g, '\\t').replace(/\r/g, '\\r');
}

const lines = [];
lines.push('package io.github.liroxlabs.shopee.api.media;');
lines.push('');
lines.push('/**');
lines.push(' * Canned response fixtures for the Media module tests. Each');
lines.push(' * constant is the official doc sample (response_sample[0]) of');
lines.push(' * the matching endpoint; doc placeholder envelopes were');
lines.push(' * normalized to the empty success envelope, all payload values');
lines.push(' * kept verbatim.');
lines.push(' *');
lines.push(' * <p>The upload part / complete / cancel endpoints answer with');
lines.push(' * the success envelope only (no {@code response} object).');
lines.push(' */');
lines.push('public final class MediaFixtures {');
lines.push('');
lines.push('    private MediaFixtures() {');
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