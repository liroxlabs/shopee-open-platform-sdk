// Validates every JSON fixture constant in ShopeeAmsApiTest.java.
const fs = require('fs');
const src = fs.readFileSync(
    'src/test/java/io/github/liroxlabs/shopee/api/ams/ShopeeAmsApiTest.java', 'utf8');
const REQUEST_ID = 'b937c04e554847789cbf3fe33a0ad5f1';
const TASK_ID = 'abcd-abcd-abcd';
const re = /private static final String ([A-Z0-9_]+) =\s*\n([\s\S]*?);\n/g;
let m, bad = 0, good = 0;
while ((m = re.exec(src)) !== null) {
  const name = m[1];
  if (!/(^|_)OK$/.test(name) && name !== 'OK_VOID') { continue; }
  const expr = m[2].trim().replace(/\s*\+\s*\n\s*/g, '');
  let s;
  try { s = eval(expr); }
  catch (e) { console.log(name, 'EVAL-ERR', e.message); bad++; continue; }
  try { JSON.parse(s); console.log(name, 'VALID len=' + s.length); good++; }
  catch (e) { console.log(name, 'INVALID', e.message); bad++; }
}
console.log('checked:', 'valid=' + good, 'invalid=' + bad);