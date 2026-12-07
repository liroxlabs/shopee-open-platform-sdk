const fs = require('fs');
const src = fs.readFileSync('src/test/java/io/github/liroxlabs/shopee/api/product/ShopeeProductApiTest.java', 'utf8');
function extract(name) {
  const re = new RegExp('private static final String ' + name + ' =\\s*\\n([\\s\\S]*?);\\n', 'm');
  const m = src.match(re);
  if (!m) { console.log(name, 'NOT FOUND'); return; }
  const expr = m[1].trim().replace(/\s*\+\s*/g, ' + ');
  let s;
  try { s = eval(expr); } catch (e) { console.log(name, 'EVAL FAIL', e.message); return; }
  try { JSON.parse(s); console.log(name, 'VALID len=' + s.length); }
  catch (e) {
    const mm = /position (\d+)/.exec(e.message);
    const pos = mm ? parseInt(mm[1], 10) : 0;
    console.log(name, 'INVALID', e.message);
    console.log('context:', JSON.stringify(s.slice(pos - 70, pos + 70)));
  }
}
for (const n of ['CONTENT_DIAGNOSIS_OK', 'SIZE_CHART_DETAIL_OK', 'VARIATIONS_OK', 'ATTR_VALUE_LIST_OK', 'KIT_IMAGE_OK', 'TENURE_INFO_OK', 'SET_TENURE_OK', 'DIAGNOSIS_LIST_OK', 'CERT_RULE_OK', 'UNPACKAGED_MODEL_OK', 'SIZE_CHART_LIST_OK']) extract(n);