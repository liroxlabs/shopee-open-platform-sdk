// Print exact raw required flag + description of every SBS request param.
const fs = require('fs');
const path = require('path');

const DIR = __dirname;
const files = fs.readdirSync(DIR).filter(f => f.endsWith('.json')).sort();
for (const f of files) {
  const j = JSON.parse(fs.readFileSync(path.join(DIR, f), 'utf8'));
  let params = j.params;
  if (typeof params === 'string') { try { params = JSON.parse(params); } catch (e) {} }
  console.log('== ' + j.api_name);
  for (const p of (params.request_params || [])) {
    let desc = (p.description || '').replace(/<[^>]+>/g, '').replace(/\s+/g, ' ').trim();
    console.log('  ' + p.name + '  required=' + JSON.stringify(p.required) + '  type=' + p.type);
    if (desc) console.log('       desc: ' + desc.slice(0, 160));
  }
}