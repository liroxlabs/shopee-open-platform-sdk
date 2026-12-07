// Print the top-level keys and params keys of add_follow_prize.
const fs = require('fs');
const path = require('path');

const j = JSON.parse(fs.readFileSync(path.join(__dirname, 'add_follow_prize.json'), 'utf8'));
console.log('top keys:', Object.keys(j));
let params = j.params;
if (typeof params === 'string') { params = JSON.parse(params); }
console.log('params keys:', Object.keys(params));
for (const p of params.request_params) {
  console.log('-', p.name, p.type, p.required, 'sample=', JSON.stringify(p.sample));
}