const https = require('https');
function get(url) {
  return new Promise((resolve, reject) => {
    https.get(url, res => {
      if (res.statusCode >= 300 && res.statusCode < 400 && res.headers.location) {
        res.resume();
        return resolve(get(res.headers.location));
      }
      let buf = '';
      res.setEncoding('utf8');
      res.on('data', d => buf += d);
      res.on('end', () => resolve({ status: res.statusCode, body: buf }));
    }).on('error', reject);
  });
}
(async () => {
  for (const n of ['create_auto_product_ads', 'edit_auto_product_ads']) {
    const u = 'https://archive.org/wayback/available?url=' +
      encodeURIComponent(`open.shopee.com/documents/v2/v2.ads.${n}?module=117&type=1`);
    try {
      const { status, body } = await get(u);
      console.log(n, status, body.slice(0, 400));
    } catch (e) {
      console.log(n, 'ERR', e.message);
    }
  }
})();