const fs = require('fs');
const path = require('path');
const file = path.resolve(__dirname, '..', '..', '..', 'src', 'test', 'java', 'com', 'lizhibao', 'toolbox', 'shopee', 'api', 'globalproduct', 'GlobalProductFixtures.java');
const t = fs.readFileSync(file, 'utf8');
const re = /public static final String (\w+) =\s*\n(\s*)"((?:[^"\\]|\\.)*)";/g;
const out = {};
let m;
while ((m = re.exec(t)) !== null) out[m[1]] = JSON.parse(JSON.parse('"' + m[3] + '"'));
const targets = [
  'GET_CATEGORY_OK', 'GET_ATTRIBUTE_TREE_OK', 'GET_GLOBAL_ITEM_INFO_OK', 'GET_GLOBAL_MODEL_LIST_OK',
  'GET_PUBLISHABLE_SHOP_OK', 'GET_PUBLISHED_LIST_OK', 'GET_SHOP_PUBLISHABLE_STATUS_OK',
  'GET_SIZE_CHART_DETAIL_OK', 'GET_PUBLISH_TASK_RESULT_OK', 'GET_BRAND_LIST_OK',
  'GET_GLOBAL_ITEM_LIST_OK', 'DELETE_GLOBAL_MODEL_OK', 'GET_RECOMMEND_ATTRIBUTE_OK'
];
for (const n of targets) {
  const s = JSON.stringify(out[n]);
  console.log('=== ' + n + ' (' + s.length + ' chars)');
  console.log(s.length <= 3000 ? s : s.slice(0, 3000) + ' ...[truncated]');
  console.log();
}