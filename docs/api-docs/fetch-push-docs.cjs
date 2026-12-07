// Fetch all push-mechanism topic docs from open.shopee.com (anonymous, read-only).
// Data source discovered in SPA bundle:
//   GET /opservice/api/v1/push/category?language_code=en  -> sidebar tree (35 topics, 8 categories)
//   GET /opservice/api/v1/push/doc?push_api_id=<id>       -> per-topic spec (push_code, push_params, push_content, retry)
// Output:
//   docs/api-docs/push/_category.json
//   docs/api-docs/push/<push_api_name>.json   (raw response)
//   prints a summary table to stdout
'use strict';
const fs = require('fs');
const path = require('path');

const BASE = 'https://open.shopee.com/opservice/api/v1';
const OUT = __dirname + '\\push';

async function getJson(url, tries = 4) {
  let lastErr;
  for (let i = 0; i < tries; i++) {
    try {
      const res = await fetch(url, { headers: { 'Accept': 'application/json' } });
      if (!res.ok) throw new Error('HTTP ' + res.status);
      return await res.json();
    } catch (e) {
      lastErr = e;
      await new Promise(r => setTimeout(r, 1500 * (i + 1)));
    }
  }
  throw new Error('failed: ' + url + ' :: ' + lastErr);
}

(async () => {
  fs.mkdirSync(OUT, { recursive: true });

  const cat = await getJson(BASE + '/push/category?language_code=en');
  fs.writeFileSync(path.join(OUT, '_category.json'), JSON.stringify(cat, null, 2));

  const topics = [];
  for (const c of cat.category) {
    for (const p of c.push) topics.push({ ...p, category: c.category_name, categoryId: c.category_id });
  }
  console.log('topics:', topics.length);

  const summary = [];
  let failed = 0;
  for (const t of topics) {
    try {
      const doc = await getJson(BASE + '/push/doc?push_api_id=' + t.push_api_id);
      const api = doc.push_api || {};
      fs.writeFileSync(path.join(OUT, t.push_api_name + '.json'), JSON.stringify(doc, null, 2));
      // count top-level fields of data object in push_params
      let paramCount = 0, hasSamples = false;
      try {
        const pp = JSON.parse(api.push_params || '[]');
        const dataNode = pp.find(x => x.name === 'data');
        paramCount = dataNode && dataNode.children ? dataNode.children.length : (pp.length ? pp.length : 0);
        const pc = JSON.parse(api.push_content || '{}');
        const rc = pc.raw_content || [];
        hasSamples = rc.some(n => n.name === 'codeBlock');
      } catch (e) { /* ignore parse issues, note below */ }
      summary.push({
        id: t.push_api_id,
        name: t.push_api_name,
        category: t.category,
        push_code: api.push_code,
        description: (api.description || '').slice(0, 60),
        retry: JSON.stringify(api.retry_strategy),
        timeout: api.push_timeout,
        paramCount,
        hasSamples
      });
      console.log('OK', t.push_api_id, t.push_api_name, 'code=' + api.push_code);
    } catch (e) {
      failed++;
      summary.push({ id: t.push_api_id, name: t.push_api_name, category: t.category, error: String(e) });
      console.log('FAIL', t.push_api_id, t.push_api_name, e);
    }
    await new Promise(r => setTimeout(r, 300));
  }

  fs.writeFileSync(path.join(OUT, '_summary.json'), JSON.stringify(summary, null, 2));
  console.log('\n=== SUMMARY ===');
  for (const s of summary) {
    if (s.error) console.log(`FAIL  ${String(s.id).padEnd(3)} ${s.name.padEnd(40)} ${s.error}`);
    else console.log(`OK    ${String(s.id).padEnd(3)} code=${String(s.push_code).padEnd(3)} ${s.name.padEnd(40)} params=${s.paramCount} samples=${s.hasSamples} retry=${s.retry}`);
  }
  console.log('\nfailed:', failed);
})().catch(e => { console.error(e); process.exit(1); });