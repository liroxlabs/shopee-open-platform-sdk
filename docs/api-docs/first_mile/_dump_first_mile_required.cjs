const fs = require('fs');
const path = require('path');
const dir = __dirname;
const files = fs.readdirSync(dir).filter(f => f.endsWith('.json')).sort();
for (const f of files) {
  const j = JSON.parse(fs.readFileSync(path.join(dir, f), 'utf8'));
  let req = [];
  try {
    const p = JSON.parse(j.params);
    req = (p.request_params || []).map(x => `${x.name}(${x.type}${x.required === 'True' ? ',REQ' : ''})`).join(', ');
  } catch (e) { req = 'PARSE-ERR ' + e.message; }
  const common = j.common_params ? JSON.parse(j.common_params).map(c => c.name).join(',') : '(none)';
  let sample = 'NO-SAMPLE';
  if (j.response_sample && String(j.response_sample).trim()) {
    const s = String(j.response_sample);
    sample = (s === '[]' || s === '(none)') ? 'EMPTY-SAMPLE' : 'sample-ok(' + s.length + ')';
  }
  console.log(`== ${j.api_name} | api_type=${j.api_type} | method=${j.method} | ${j.path}`);
  console.log(`   common: [${common}]`);
  console.log(`   req: [${req}]`);
  console.log(`   ${sample}`);
}