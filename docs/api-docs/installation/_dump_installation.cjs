// Dump api_type, method, exact required flags and sub_params of the Installation docs.
const fs = require('fs');
const path = require('path');

const DIR = __dirname;
const files = fs.readdirSync(DIR).filter(f => f.endsWith('.json')).sort();
for (const f of files) {
  const j = JSON.parse(fs.readFileSync(path.join(DIR, f), 'utf8'));
  let params = j.params;
  if (typeof params === 'string') { try { params = JSON.parse(params); } catch (e) {} }
  console.log('== ' + j.api_name);
  console.log('   api_type=' + j.api_type + ' method=' + j.method + ' (' + (j.method === 1 ? 'POST' : 'GET') + ') path=' + j.path);
  for (const p of (params.request_params || [])) {
    let desc = (p.description || '').replace(/<[^>]+>/g, '').replace(/\s+/g, ' ').trim();
    let s = '  ' + p.name + '  required=' + JSON.stringify(p.required) + '  type=' + p.type;
    if (p.sub_params && p.sub_params.length) {
      s += ' { ' + p.sub_params.map(sp => sp.name + ':' + sp.type + ' req=' + JSON.stringify(sp.required)).join(', ') + ' }';
    }
    console.log(s);
    if (desc) console.log('       desc: ' + desc.slice(0, 200));
  }
}