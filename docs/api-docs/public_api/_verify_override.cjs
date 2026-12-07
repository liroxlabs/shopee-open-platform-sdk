// Verify the get_access_token OVERRIDE values against the raw sample.
const fs = require('fs');
const path = require('path');

const j = JSON.parse(fs.readFileSync(path.join(__dirname, 'get_access_token.json'), 'utf8'));
const arr = JSON.parse(j.response_sample);
const raw = arr[0].value;

const checks = {
  request_id: /"request_id":\s*"([^"]+)"/,
  shop_id_list: /"shop_id_list":\s*(\[[^\]]+\])/,
  access_token: /"access_token":\s*"([^"]+)"/,
  refresh_token: /"refresh_token":\s*"([^"]+)"/,
  expire_in: /"expire_in":\s*(\d+)/,
};
for (const [k, re] of Object.entries(checks)) {
  const m = raw.match(re);
  console.log(k + ': ' + (m ? m[1] : 'NOT FOUND'));
}