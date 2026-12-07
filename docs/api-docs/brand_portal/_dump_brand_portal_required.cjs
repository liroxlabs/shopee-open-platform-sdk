// Dump api_type, method, and real required flags from the raw BrandPortal doc JSONs.
const fs = require('fs');
const path = require('path');

const DIR = __dirname;
const files = fs.readdirSync(DIR).filter(f => f.endsWith('.json')).sort();
for (const f of files) {
  const j = JSON.parse(fs.readFileSync(path.join(DIR, f), 'utf8'));
  let params = j.params;
  if (typeof params === 'string') { try { params = JSON.parse(params); } catch (e) {} }
  const req = (params && params.request_params)
    ? params.request_params.map(p => p.name + ':' + p.type + (p.required ? ' REQ' : ''))
    : [];
  console.log('== ' + j.api_name);
  console.log('   api_type=' + j.api_type + ' method=' + j.method + ' (' + (j.method === 1 ? 'POST' : 'GET') + ') path=' + j.path);
  console.log('   params: ' + (req.join(', ') || '(none)'));
}