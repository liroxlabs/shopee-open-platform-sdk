// Dump a consolidated human-readable schema for all 35 push topics:
//   - push_params tree (nested name:type = sample, with descriptions stripped of HTML)
//   - sample payloads extracted from push_content raw_content codeBlocks
// Output: docs/api-docs/push/_schema_dump.txt
'use strict';
const fs = require('fs');
const path = require('path');
const DIR = __dirname + '\\push';

function stripHtml(s) {
  if (!s) return '';
  return String(s).replace(/<br\s*\/?>/gi, ' ').replace(/<[^>]+>/g, '').replace(/&nbsp;/g, ' ').replace(/&amp;/g, '&').replace(/&quot;/g, '"').replace(/&lt;/g, '<').replace(/&gt;/g, '>').replace(/\s+/g, ' ').trim();
}

const cat = JSON.parse(fs.readFileSync(path.join(DIR, '_category.json'), 'utf8'));
const topics = [];
for (const c of cat.category) for (const p of c.push) topics.push({ ...p, category: c.category_name });
topics.sort((a, b) => a.category.localeCompare(b.category) || a.push_api_name.localeCompare(b.push_api_name));

const out = [];
out.push('# Push mechanism topic schemas (fetched ' + new Date().toISOString() + ')');
out.push('# Source: open.shopee.com /opservice/api/v1/push/category + /push/doc?push_api_id=<id>');
out.push('');

for (const t of topics) {
  const file = path.join(DIR, t.push_api_name + '.json');
  const doc = JSON.parse(fs.readFileSync(file, 'utf8'));
  const api = doc.push_api || {};
  out.push('============================================================');
  out.push('TOPIC ' + t.push_api_name + '  [push_api_id=' + t.push_api_id + ', code=' + api.push_code + ', category=' + t.category + ']');
  out.push('description: ' + stripHtml(api.description));
  out.push('retry: ' + JSON.stringify(api.retry_strategy) + '  timeout=' + api.push_timeout + '  guarantee=' + api.push_guarantee);
  out.push('--- push_params (envelope level: shop_id/code/timestamp + data) ---');

  let params = [];
  try { params = JSON.parse(api.push_params || '[]'); } catch (e) { out.push('  <push_params unparseable>'); }
  const dataNode = params.find(p => p.name === 'data');
  const topNodes = params.filter(p => p.name !== 'data');

  function walk(nodes, depth) {
    for (const n of nodes) {
      const pad = '  '.repeat(depth + 1);
      let line = pad + n.name + ' : ' + (n.type || '?');
      if (n.sample) line += ' = ' + n.sample;
      if (n.required !== null && n.required !== undefined) line += ' required=' + n.required;
      out.push(line);
      const desc = stripHtml(n.description);
      if (desc && desc !== line.trim()) out.push(pad + '    // ' + desc);
      if (n.children && n.children.length) walk(n.children, depth + 1);
    }
  }
  out.push('  data (object)  // ' + stripHtml(dataNode && dataNode.description || ''));
  walk(dataNode ? dataNode.children : [], 0);
  out.push('  [envelope]');
  walk(topNodes, 0);

  out.push('--- push_content samples ---');
  let content = {};
  try { content = JSON.parse(api.push_content || '{}'); } catch (e) { out.push('  <push_content unparseable>'); }
  const rc = content.raw_content || [];
  let sampleIdx = 0;
  let lastPara = '';
  for (const n of rc) {
    if (n.name === 'paragraph' && n.children && n.children.length) {
      lastPara = stripHtml((n.children[0] || {}).data || '');
    } else if (n.name === 'codeBlock' && n.children && n.children.length) {
      sampleIdx++;
      const raw = (n.children[0] || {}).data || '';
      out.push('  [sample ' + sampleIdx + ']' + (lastPara ? '  (' + lastPara + ')' : ''));
      try {
        out.push('  ' + JSON.stringify(JSON.parse(raw), null, 2).split('\n').map(l => '  ' + l).join('\n'));
      } catch (e) {
        out.push('  ' + raw);
      }
      lastPara = '';
    }
  }
  if (sampleIdx === 0) out.push('  <no samples in doc>');
  out.push('');
}

fs.writeFileSync(path.join(DIR, '_schema_dump.txt'), out.join('\n'), 'utf8');
console.log('wrote', path.join(DIR, '_schema_dump.txt'), fs.statSync(path.join(DIR, '_schema_dump.txt')).size, 'bytes');