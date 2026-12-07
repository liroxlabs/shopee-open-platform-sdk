// Inspect required flags of add_global_item / update_global_item / init_tier_variation.
const fs = require('fs');
for (const f of ['add_global_item', 'update_global_item', 'init_tier_variation', 'create_publish_task']) {
  const d = JSON.parse(fs.readFileSync(`docs/api-docs/global_product/${f}.json`, 'utf8'));
  let p = d.params;
  if (typeof p === 'string') { try { p = JSON.parse(p); } catch (e) {} }
  const rp = p && p.request_params;
  const arr = Array.isArray(rp) ? rp : (rp ? Object.keys(rp) : []);
  console.log('== ' + f);
  if (Array.isArray(rp)) {
    for (const x of rp) console.log('  ' + x.name + ' required=' + x.required);
  } else if (rp) {
    for (const k of Object.keys(rp)) console.log('  ' + k + ' required=' + (rp[k].required ?? rp[k].required));
  } else {
    console.log('  (no request_params)');
  }
}