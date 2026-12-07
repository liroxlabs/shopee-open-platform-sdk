// Dump api_type, method, required flags and sub_params of the FollowPrize docs.
const fs = require('fs');
const path = require('path');

const DIR = __dirname;
const files = fs.readdirSync(DIR).filter(f => f.endsWith('.json')).sort();
for (const f of files) {
  const j = JSON.parse(fs.readFileSync(path.join(DIR, f), 'utf8'));
  let params = j.params;
  if (typeof params === 'string') { try { params = JSON.parse(params); } catch (e) {} }
  const req = (params && params.request_params)
    ? params.request_params.map(p => {
        let s = p.name + ':' + p.type + (p.required ? ' REQ' : '');
        if (p.sub_params && p.sub_params.length) {
          s += ' { ' + p.sub_params.map(sp => sp.name + ':' + sp.type + (sp.required ? ' REQ' : '')).join(', ') + ' }';
        }
        return s;
      })
    : [];
  console.log('== ' + j.api_name);
  console.log('   api_type=' + j.api_type + ' method=' + j.method + ' (' + (j.method === 1 ? 'POST' : 'GET') + ') path=' + j.path);
  console.log('   params: ' + (req.join('\n            ') || '(none)'));
}