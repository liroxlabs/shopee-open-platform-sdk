// Probe the doc service for the BusinessInsights endpoint name variants.
const https = require('https');

const BASE = 'https://open.shopee.com/opservice/api/v1/doc/api/?';
const Q = 'SPC_CDS=74dc7368-16d8-4d12-962d-628e0d16f846&SPC_CDS_VER=2&version=2&api_name=';

const variants = [
  'v2.business_insights.get_marketing_hot_listing',
  'business_insights.get_marketing_hot_listing',
  'v2.insights.get_marketing_hot_listing',
  'v2.marketing_insights.get_marketing_hot_listing',
  'v2.marketing.get_marketing_hot_listing',
  'v2.business.get_marketing_hot_listing',
];

function fetchText(url) {
  return new Promise((resolve, reject) => {
    https.get(url, res => {
      if (res.statusCode >= 300 && res.statusCode < 400 && res.headers.location) {
        res.resume();
        return resolve(fetchText(res.headers.location));
      }
      let buf = '';
      res.setEncoding('utf8');
      res.on('data', d => buf += d);
      res.on('end', () => resolve({ status: res.statusCode, body: buf }));
    }).on('error', reject);
  });
}

const sleep = ms => new Promise(r => setTimeout(r, ms));

(async () => {
  for (const v of variants) {
    try {
      const { status, body } = await fetchText(BASE + Q + encodeURIComponent(v));
      console.log(v, '=>', status, body.slice(0, 160).replace(/\n/g, ' '));
    } catch (e) {
      console.log(v, '=> ERROR', e.message);
    }
    await sleep(400);
  }
})();