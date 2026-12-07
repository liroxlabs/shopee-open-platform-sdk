// Fetch official doc JSONs (read-only spec content) for the ShopFlashSale module
// into docs/api-docs/push/. Same endpoint/behavior as fetch-modules.cjs.
const https = require('https');
const fs = require('fs');
const path = require('path');

const BASE = 'https://open.shopee.com/opservice/api/v1/doc/api/?';
const Q = 'SPC_CDS=74dc7368-16d8-4d12-962d-628e0d16f846&SPC_CDS_VER=2&version=2&api_name=';

const names = fs.readFileSync(path.join(__dirname, '_shop_flash_sale_names.txt'), 'utf8')
  .split(',').map(s => s.trim()).filter(Boolean);

function fetchJson(url) {
  return new Promise((resolve, reject) => {
    https.get(url, res => {
      if (res.statusCode >= 300 && res.statusCode < 400 && res.headers.location) {
        res.resume();
        return resolve(fetchJson(res.headers.location));
      }
      let buf = '';
      res.setEncoding('utf8');
      res.on('data', d => buf += d);
      res.on('end', () => resolve({ status: res.statusCode, body: buf }));
    }).on('error', reject);
  });
}

const sleep = ms => new Promise(r => setTimeout(r, ms));
const dir = path.join('docs', 'api-docs', 'shop_flash_sale');
fs.mkdirSync(dir, { recursive: true });

(async () => {
  const summary = [];
  for (const n of names) {
    const api = `v2.shop_flash_sale.${n}`;
    const file = path.join(dir, n + '.json');
    if (fs.existsSync(file)) { summary.push([api, 'cached']); continue; }
    try {
      let data = null;
      for (let attempt = 1; attempt <= 4; attempt++) {
        const { status, body } = await fetchJson(BASE + Q + encodeURIComponent(api));
        if (status === 200) {
          try {
            const parsed = JSON.parse(body);
            if (parsed.api_name && String(parsed.api_name).trim() === api) {
              data = parsed; fs.writeFileSync(file, body); break;
            }
          } catch (e) { /* retry */ }
        }
        await sleep(800 * attempt);
      }
      if (!data) throw new Error('failed after 4 attempts (last status may indicate login required)');
      let params = data.params;
      if (typeof params === 'string') { try { params = JSON.parse(params); } catch (e) {} }
      const reqCount = params && params.request_params
        ? (Array.isArray(params.request_params) ? params.request_params.length : Object.keys(params.request_params).length)
        : 0;
      summary.push([api, 'http=200', 'method=' + data.method, 'reqParams=' + reqCount, fs.statSync(file).size + 'B']);
    } catch (e) {
      summary.push([api, 'ERROR ' + e.message]);
    }
    await sleep(300);
  }
  console.log('api | meta');
  for (const row of summary) console.log(row.join(' | '));
  const ok = summary.filter(r => r[1].startsWith('http=200') || r[1] === 'cached').length;
  console.log(`\nOK: ${ok}/${summary.length}`);
})();