// Concatenate the Installation module spec md files into one readable file.
const fs = require('fs');
const path = require('path');

const DIR = path.join(__dirname, 'installation', 'spec');
const OUT = path.join(__dirname, '_installation_specs_all.txt');
const files = fs.readdirSync(DIR).filter(f => f.endsWith('.md')).sort();
let out = '';
for (const f of files) {
  out += fs.readFileSync(path.join(DIR, f), 'utf8');
  out += '\n\n';
}
fs.writeFileSync(OUT, out, 'utf8');
console.log('wrote', OUT, out.length, 'chars,', files.length, 'specs');