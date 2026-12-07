const fs = require('fs');
const path = require('path');
const dir = __dirname;
for (const f of ['check_create_gms_product_campaign_eligibility.json',
                 'list_gms_user_deleted_item.json',
                 'get_recommended_item_list.json']) {
  const j = JSON.parse(fs.readFileSync(path.join(dir, f), 'utf8'));
  console.log('==', f);
  console.log('raw response_sample:', String(j.response_sample).slice(0, 400));
}