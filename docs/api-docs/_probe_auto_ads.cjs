const https = require('https');
const BASE = 'https://open.shopee.com/opservice/api/v1/doc/api/?';
const Q = 'SPC_CDS=74dc7368-16d8-4d12-962d-628e0d16f846&SPC_CDS_VER=2&version=2&api_name=';
for (const n of ['create_auto_product_ads', 'edit_auto_product_ads']) {
  const api = `v2.ads.${n}`;
  https.get(BASE + Q + encodeURIComponent(api), res => {
    let buf = '';
    res.setEncoding('utf8');
    res.on('data', d => buf += d);
    res.on('end', () => {
      console.log(api, 'status=' + res.statusCode, 'len=' + buf.length,
        'head=' + JSON.stringify(buf.slice(0, 200)));
    });
  }).on('error', e => console.log(api, 'ERR', e.message));
}