const https = require('https');
const urls = [
  'https://open.shopee.com/opservice/api/v1/doc/api/?SPC_CDS=74dc7368-16d8-4d12-962d-628e0d16f846&SPC_CDS_VER=2&version=1&api_name=' + encodeURIComponent('v2.ads.create_auto_product_ads'),
  'https://open.shopee.com/opservice/api/v1/doc/api/?SPC_CDS=74dc7368-16d8-4d12-962d-628e0d16f846&SPC_CDS_VER=2&api_name=' + encodeURIComponent('v2.ads.create_auto_product_ads'),
];
for (const u of urls) {
  https.get(u, res => {
    let buf = '';
    res.setEncoding('utf8');
    res.on('data', d => buf += d);
    res.on('end', () => console.log(u.slice(0, 120), 'status=' + res.statusCode, 'len=' + buf.length, 'head=' + JSON.stringify(buf.slice(0, 150))));
  }).on('error', e => console.log('ERR', e.message));
}