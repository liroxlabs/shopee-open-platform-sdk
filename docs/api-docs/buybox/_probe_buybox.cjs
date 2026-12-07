// Probe what the doc service actually returns for v2.buybox.get_buybox_models_by_shop_id.
const https = require('https');

const url = 'https://open.shopee.com/opservice/api/v1/doc/api/?SPC_CDS=74dc7368-16d8-4d12-962d-628e0d16f846&SPC_CDS_VER=2&version=2&api_name=' +
  encodeURIComponent('v2.buybox.get_buybox_models_by_shop_id');

https.get(url, res => {
  if (res.statusCode >= 300 && res.statusCode < 400 && res.headers.location) {
    console.log('REDIRECT ->', res.headers.location);
    res.resume();
    return;
  }
  let buf = '';
  res.setEncoding('utf8');
  res.on('data', d => buf += d);
  res.on('end', () => {
    console.log('status=' + res.statusCode);
    console.log('content-type=' + (res.headers['content-type'] || ''));
    console.log('body(' + buf.length + '): ' + buf.slice(0, 800));
  });
}).on('error', e => console.log('ERR', e.message));