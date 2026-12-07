const fs = require('fs');
const path = require('path');
const dir = path.resolve(__dirname, '..', '..', '..', 'src', 'main', 'java', 'com', 'lizhibao', 'toolbox', 'shopee', 'api', 'globalproduct', 'model', 'request');
for (const f of fs.readdirSync(dir).sort()) {
  const t = fs.readFileSync(path.join(dir, f), 'utf8');
  // print from 'private void validate' (or validate()) to its closing brace, plus toQueryParams/toPayload key puts
  const m = t.match(/(public void validate\(\) \{[\s\S]*?\n    \})/);
  if (m) {
    console.log('### ' + f);
    console.log(m[1]);
    console.log();
  }
  const q = t.match(/(public Map<String, \w+> to(QueryParams|Payload)\(\) \{[\s\S]*?\n    \})/g);
  if (q) {
    for (const s of q) {
      const keys = s.match(/m\.put\("([^"]+)"/g) || [];
      console.log('KEYS ' + f + ': ' + keys.map(k => k.replace('m.put("', '')).join(', '));
    }
  }
}