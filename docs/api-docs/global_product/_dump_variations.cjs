const fs = require('fs');
const path = require('path');
const file = path.resolve(__dirname, '..', '..', '..', 'src', 'test', 'java', 'com', 'lizhibao', 'toolbox', 'shopee', 'api', 'globalproduct', 'GlobalProductFixtures.java');
const t = fs.readFileSync(file, 'utf8');
const re = /public static final String (\w+) =\s*\n(\s*)"((?:[^"\\]|\\.)*)";/g;
const out = {};
let m;
while ((m = re.exec(t)) !== null) out[m[1]] = JSON.parse(JSON.parse('"' + m[3] + '"'));
// variations: show full data (first 1500 chars)
console.log('=== GET_VARIATIONS_OK data (first 1500)');
console.log(JSON.stringify(out.GET_VARIATIONS_OK).slice(0, 1500));
console.log();
// global_item_limit full
console.log('=== GET_GLOBAL_ITEM_LIMIT_OK full');
console.log(JSON.stringify(out.GET_GLOBAL_ITEM_LIMIT_OK));
console.log();
// category_recommend full
console.log('=== CATEGORY_RECOMMEND_OK full');
console.log(JSON.stringify(out.CATEGORY_RECOMMEND_OK));