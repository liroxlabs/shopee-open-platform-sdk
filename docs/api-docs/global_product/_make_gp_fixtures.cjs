// Generates src\test\java\com\lizhibao\toolbox\shopee\api\globalproduct\GlobalProductFixtures.java
// from docs\api-docs\global_product\*.json response_sample[0].
const fs = require('fs');
const path = require('path');

const dir = __dirname;
const files = fs.readdirSync(dir).filter(f => f.endsWith('.json')).sort();

// Spec-shaped fixtures for endpoints whose doc sample is empty.
const REQ_ID = '98eae35efff24dd0974c21a847127184';
const OVERRIDE = {
  add_global_item: JSON.stringify({
    error: '', message: '', warning: '', request_id: REQ_ID,
    response: { global_item_id: 12345 }
  }),
  get_global_item_limit: JSON.stringify({
    error: '', message: '', warning: '', request_id: REQ_ID,
    response: {
      price_limit: { min_limit: 1.0, max_limit: 99999.9 },
      stock_limit: { min_limit: 1, max_limit: 9999999 },
      global_item_name_length_limit: { min_limit: 1, max_limit: 255 },
      global_item_image_count_limit: { min_limit: 1, max_limit: 9 },
      global_item_description_length_limit: { min_limit: 1, max_limit: 100000 },
      tier_variation_name_length_limit: { min_limit: 1, max_limit: 64 },
      tier_variation_option_length_limit: { min_limit: 1, max_limit: 128 },
      text_length_multiplier: 2.0,
      extended_description_limit: {
        description_text_length_min: 1, description_text_length_max: 100000,
        description_image_num_min: 0, description_image_num_max: 30,
        description_image_width_min: 100, description_image_height_min: 100,
        description_image_aspect_ratio_min: 0.3, description_image_aspect_ratio_max: 3.0
      },
      dts_limit: { days_to_ship_range_list: [{ min_limit: 0, max_limit: 30 }] },
      weight_limit: { weight_mandatory: true },
      dimension_limit: { dimension_mandatory: false },
      size_chart_limit: {
        size_chart_mandatory: false, support_image_size_chart: true,
        support_template_size_chart: true
      }
    }
  }),
  get_local_adjustment_rate: JSON.stringify({
    error: '', message: '', warning: '', request_id: REQ_ID,
    response: { local_adjustment_rate: 1.2 }
  }),
  search_global_attribute_value_list: JSON.stringify({
    error: '', message: '', warning: '', request_id: REQ_ID,
    response: {
      value_list: [
        { value_id: 38173, value_name: 'Red' },
        { value_id: 38174, value_name: 'Blue' }
      ],
      page_info: { cursor: 0, has_next: true }
    }
  })
};

const out = [];
out.push('package io.github.liroxlabs.shopee.api.globalproduct;');
out.push('');
out.push('/**');
out.push(' * Canned response fixtures for the GlobalProduct module tests.');
out.push(' * Each constant is the official doc sample (response_sample[0]) of');
out.push(' * the matching endpoint; doc placeholders were kept verbatim.');
out.push(' */');
out.push('public final class GlobalProductFixtures {');
out.push('');
out.push('    private GlobalProductFixtures() {');
out.push('    }');
out.push('');

for (const f of files) {
  const name = f.replace(/\.json$/, '');
  const j = JSON.parse(fs.readFileSync(path.join(dir, f), 'utf8'));
  let sample = null;
  if (typeof j.response_sample === 'string' && j.response_sample.trim() !== '') {
    const arr = JSON.parse(j.response_sample);
    if (Array.isArray(arr) && arr.length > 0 && arr[0] && typeof arr[0].value === 'string') {
      sample = arr[0].value;
    }
  }
  if (sample == null || sample.trim() === '') {
    if (OVERRIDE[name]) {
      sample = OVERRIDE[name];
      console.log('  using spec-shaped fixture for ' + f);
    } else {
      sample = '{"error":"","message":"","request_id":"98eae35efff24dd0974c21a847127184"}';
    }
  }
  // Normalize doc "-" placeholders in the envelope (same convention as the
  // other modules: "-" means empty). String-level so big numbers are kept
  // at full precision (no JSON.parse round-trip).
  sample = sample
    .replace(/"error":\s*"-"/g, '"error":""')
    .replace(/"message":\s*"-"/g, '"message":""')
    .replace(/"warning":\s*"-"/g, '"warning":""')
    .replace(/"request_id":\s*"-"/g, '"request_id":"' + REQ_ID + '"');
  // validate it parses; repair truncated samples by closing open braces
  let parsed;
  try {
    parsed = JSON.parse(sample);
  } catch (e0) {
    sample = sample.replace(/,(\s*[}\]])/g, '$1'); // strip trailing commas
    try {
      parsed = JSON.parse(sample);
      console.log('  stripped trailing commas in ' + f);
    } catch (e1) {
      e = e1;
    }
  }
  try {
    if (parsed) { /* ok */ } else { throw new Error('reparse'); }
  } catch (e) {
    let depth = 0;
    let inStr = false;
    let esc = false;
    const stack = [];
    for (let i = 0; i < sample.length; i++) {
      const c = sample[i];
      if (inStr) {
        if (esc) { esc = false; }
        else if (c === '\\') { esc = true; }
        else if (c === '"') { inStr = false; }
        continue;
      }
      if (c === '"') { inStr = true; }
      else if (c === '{' || c === '[') { depth++; stack.push(c); }
      else if (c === '}' || c === ']') { depth--; stack.pop(); }
    }
    let repaired = sample;
    if (inStr) { repaired += '"'; }
    for (let i = stack.length - 1; i >= 0; i--) {
      repaired += stack[i] === '{' ? '}' : ']';
    }
    try {
      parsed = JSON.parse(repaired);
    } catch (e2) {
      throw new Error('invalid sample in ' + f + ': ' + e.message);
    }
    sample = repaired;
    console.log('  repaired truncated sample in ' + f);
  }
  const constName = name.toUpperCase() + '_OK';
  const literal = JSON.stringify(sample); // valid Java string literal (UTF-8 source)
  out.push('    public static final String ' + constName + ' =');
  out.push('            ' + literal + ';');
  out.push('');
  // console summary: envelope top-level keys
  const keys = Object.keys(parsed);
  console.log(name.padEnd(42), 'len=' + sample.length, 'keys=[' + keys.join(',') + ']');
}

out.push('}');
out.push('');
const target = 'src/test/java/io/github/liroxlabs/shopee/api/globalproduct/GlobalProductFixtures.java';
fs.writeFileSync(path.join(dir, '..', '..', '..', target), out.join('\n'), 'utf8');
console.log('WROTE', target, out.length, 'lines');