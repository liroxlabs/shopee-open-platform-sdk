// Clone fetch-push.cjs -> fetch-global_product.cjs with 4 targeted replaces.
const fs = require('fs');
let s = fs.readFileSync('docs/api-docs/fetch-push.cjs', 'utf8');
s = s.replace('Push module', 'GlobalProduct module');
s = s.replace("path.join(__dirname, '_push_names.txt')", "path.join(__dirname, '_global_product_names.txt')");
s = s.replace("const api = `v2.push.${n}`;", "const api = `v2.global_product.${n}`;");
s = s.replace("const dir = path.join('docs', 'api-docs', 'push');", "const dir = path.join('docs', 'api-docs', 'global_product');");
fs.writeFileSync('docs/api-docs/fetch-global_product.cjs', s);
console.log('wrote fetch-global_product.cjs');