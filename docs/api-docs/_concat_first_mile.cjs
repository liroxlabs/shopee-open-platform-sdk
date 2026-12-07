const fs = require('fs');
const path = require('path');
const dir = path.join(__dirname, 'first_mile', 'spec');
const files = fs.readdirSync(dir).filter(f => f.endsWith('.md')).sort();
let out = '';
for (const f of files) {
  out += '\n================ ' + f + ' ================\n';
  out += fs.readFileSync(path.join(dir, f), 'utf8');
}
fs.writeFileSync(path.join(__dirname, '_first_mile_specs_all.txt'), out, 'utf8');
console.log('concatenated', files.length, 'specs, total chars:', out.length);