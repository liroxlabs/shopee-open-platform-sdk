// Probe several name/version variants of the buybox doc APIs.
const https = require('https');

const variants = [
  'version=2&api_name=v2.buybox.get_buybox_models_by_shop_id',
  'version=1&api_name=v2.buybox.get_buybox_models_by_shop_id',
  'version=2&api_name=buybox.get_buybox_models_by_shop_id',
  'version=2&api_name=v2.buybox.get_buybox_models',
  'version=2&api_name=v2.buybox.query_buybox_models_by_shop_id',
];

function probe(qs) {
  return new Promise(resolve => {
    const url = 'https://open.shopee.com/opservice/api/v1/doc/api/?SPC_CDS=74dc7368-16d8-4d12-962d-628e0d16f846&SPC_CDS_VER=2&' + qs;
    https.get(url, res => {
      if (res.statusCode >= 300 && res.statusCode < 400 && res.headers.location) {
        res.resume();
        return resolve({ status: res.statusCode, body: 'REDIRECT' });
      }
      let buf = '';
      res.setEncoding('utf8');
      res.on('data', d => buf += d);
      res.on('end', () => resolve({ status: res.statusCode, body: buf.slice(0, 200) }));
    }).on('error', e => resolve({ status: 'ERR', body: e.message }));
  });
}

(async () => {
  for (const v of variants) {
    const r = await probe(v);
    console.log(v + '  =>  ' + r.status + '  ' + r.body);
  }
})();