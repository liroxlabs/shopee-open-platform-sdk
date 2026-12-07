const fs = require('fs');
const names = fs.readFileSync('docs/api-docs/_global_product_names.txt', 'utf8')
  .split(',').map(s => s.trim()).filter(Boolean);
for (const f of names) {
  if (['add_global_item','update_global_item','init_tier_variation','create_publish_task'].includes(f)) continue;
  const d = JSON.parse(fs.readFileSync(`docs/api-docs/global_product/${f}.json`, 'utf8'));
  let p = d.params;
  if (typeof p === 'string') { try { p = JSON.parse(p); } catch (e) {} }
  const rp = p && p.request_params;
  let rows = [];
  if (Array.isArray(rp)) { for (const x of rp) rows.push(x.name + '=' + x.required); }
  else if (rp) { for (const k of Object.keys(rp)) rows.push(k + '=' + (rp[k].required ? true : false)); }
  console.log(f + ' | ' + rows.join('  '));
}