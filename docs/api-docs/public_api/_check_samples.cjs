// Check whether each public_api response_sample parses as JSON.
const fs = require('fs');
const path = require('path');

const DIR = __dirname;
const files = fs.readdirSync(DIR).filter(f => f.endsWith('.json')).sort();
for (const f of files) {
  const j = JSON.parse(fs.readFileSync(path.join(DIR, f), 'utf8'));
  const arr = JSON.parse(j.response_sample);
  let raw = arr[0].value;
  try {
    const obj = JSON.parse(raw);
    console.log(f, 'OK  keys=' + Object.keys(obj).join(','));
  } catch (e) {
    console.log(f, 'INVALID: ' + e.message);
    console.log('   raw: ' + raw.replace(/\n/g, '\\n').slice(0, 300));
  }
}