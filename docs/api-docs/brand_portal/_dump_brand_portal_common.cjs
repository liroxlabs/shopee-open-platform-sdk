// Dump common_params + request sample URL of the first BrandPortal endpoint.
const fs = require('fs');
const path = require('path');

const DIR = __dirname;
const f = 'get_shop_sales_performance_detail.json';
const j = JSON.parse(fs.readFileSync(path.join(DIR, f), 'utf8'));
console.log('api_type:', j.api_type);
console.log('common_params:', JSON.stringify(j.common_params, null, 2));
let params = j.params;
if (typeof params === 'string') { params = JSON.parse(params); }
console.log('request_sample:', params.request_sample || params.common_sample || '(none)');
// print request param types/subobjects of one list param
for (const p of params.request_params) {
  if (p.type === 'object[]') {
    console.log('list param:', p.name);
    console.log(JSON.stringify(p.sub_params || p.children || p.children_params || null, null, 2).slice(0, 2000));
  }
}