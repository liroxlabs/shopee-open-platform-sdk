// Generates src/test/java/.../video/VideoFixtures.java from the fetched doc JSONs.
// response_sample is double-encoded: JSON.parse(raw) -> [{type:"JSON", value:"<json>"}]
const fs = require('fs');
const path = require('path');

const DIR = __dirname;
const OUT = path.resolve(DIR, '../../../src/test/java/io/github/liroxlabs/shopee/api/video/VideoFixtures.java');
const REQ_ID = '98eae35efff24dd0974c21a847127184';

const ENDS = [
  'delete_video',
  'edit_video_info',
  'get_cover_list',
  'get_metric_trend',
  'get_overview_performance',
  'get_prodcut_performance_list',
  'get_user_demographics',
  'get_video_detail',
  'get_video_detail_audience_distribution',
  'get_video_detail_metric_trend',
  'get_video_detail_performance',
  'get_video_detail_product_performance',
  'get_video_list',
  'get_video_performance_list',
  'post_video',
];

// The doc sample of get_user_demographics is invalid JSON (missing commas
// inside the map literals); provide a valid sample with the same values.
const OVERRIDE = {
  'get_user_demographics':
    '{\n    "error": "",\n    "message": "",\n    "request_id": "5a03a5f0-5283-48a2-8546-e1d4809046a3",\n    "response": {\n        "age": {\n            "1": 450,\n            "2": 580,\n            "3": 558,\n            "4": 530\n        },\n        "gender": {\n            "Male": 635,\n            "Female": 1483\n        },\n        "identity": {\n            "follow": 1694,\n            "unfollow": 424\n        },\n        "location": {\n            "KOTA JAKARTA SELATAN": 1270,\n            "KAB. BADUNG": 848\n        },\n        "activity": {\n            "0": 56,\n            "6": 32,\n            "18": 261,\n            "23": 189\n        },\n        "content": {\n            "Beauty & Fashion": 728,\n            "Travel": 519,\n            "Entertainment": 194\n        },\n        "shopping": {\n            "Beauty": 768,\n            "Home & Living": 549,\n            "Health": 78\n        }\n    }\n}',
};

function javaEscape(s) {
  return s.replace(/\\/g, '\\\\').replace(/"/g, '\\"')
          .replace(/\n/g, '\\n').replace(/\t/g, '\\t').replace(/\r/g, '\\r');
}

function constName(suffix) {
  return suffix.toUpperCase() + '_OK';
}

const lines = [];
lines.push('package io.github.liroxlabs.shopee.api.video;');
lines.push('');
lines.push('/**');
lines.push(' * Canned response fixtures for the Video module tests. Each');
lines.push(' * constant is the official doc sample (response_sample[0]) of');
lines.push(' * the matching endpoint; doc placeholder envelopes ("-" or');
lines.push(' * description text) were normalized to the empty success');
lines.push(' * envelope, all payload values kept verbatim.');
lines.push(' */');
lines.push('public final class VideoFixtures {');
lines.push('');
lines.push('    private VideoFixtures() {');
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