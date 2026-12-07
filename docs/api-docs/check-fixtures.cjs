const fs = require('fs');
const src = fs.readFileSync('src/test/java/io/github/liroxlabs/shopee/api/product/ShopeeProductApiTest.java', 'utf8');
function extract(name) {
  const re = new RegExp('private static final String ' + name + ' =\\s*\\n([\\s\\S]*?);\\n', 'm');
  const m = src.match(re);
  if (!m) { return null; }
  // java string concatenation -> single JS expression
  const expr = m[1].trim().replace(/\s*\+\s*\n\s*/g, '');
  return eval(expr);
}
for (const n of ['ITEM_BASE_OK', 'KIT_INFO_OK']) {
  const s = extract(n);
  try { JSON.parse(s); console.log(n, 'VALID len=' + s.length); }
  catch (e) { console.log(n, 'INVALID', e.message); }
}