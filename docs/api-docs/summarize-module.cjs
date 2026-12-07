// Generate per-API spec markdown files for a module dir:
//   docs/api-docs/<module>/spec/<name>.md  (+ SPECS.md index)
const fs = require('fs');
const path = require('path');

const mod = process.argv[2];
const dir = path.join('docs', 'api-docs', mod);
const specDir = path.join(dir, 'spec');
fs.mkdirSync(specDir, { recursive: true });

const files = fs.readdirSync(dir).filter(f => f.endsWith('.json') && !f.startsWith('_'));
let index = '';
for (const f of files) {
  const doc = JSON.parse(fs.readFileSync(path.join(dir, f), 'utf8'));
  const name = f.replace(/\.json$/, '');
  let p = doc.params;
  if (typeof p === 'string') p = JSON.parse(p);

  let out = '';
  out += `# ${doc.api_name}\n\nmethod: ${doc.method === 1 ? 'POST' : 'GET'}  path: ${doc.path}\n\n`;
  out += `## Request Parameters\n\n`;
  const dumpReq = (list, indent) => {
    for (const x of list || []) {
      out += `${indent}- ${x.name} (${x.type})${x.required ? ' REQUIRED' : ''}${x.limits ? ' limits=' + x.limits : ''}\n`;
      if (x.sample !== undefined && x.sample !== '' && x.sample !== null) {
        out += `${indent}  sample: ${String(x.sample).slice(0, 120)}\n`;
      }
      const d = (x.description || '').replace(/\r?\n/g, ' ').trim();
      if (d) out += `${indent}  desc: ${d.slice(0, 150)}\n`;
      if (x.children) dumpReq(x.children, indent + '    ');
    }
  };
  dumpReq(p.request_params, '');

  out += `\n## Response Parameters\n\n`;
  const dumpResp = (node, indent) => {
    const d = (node.description || '').replace(/\r?\n/g, ' ').trim();
    out += `${indent}${node.name} (${node.type}): ${d.slice(0, 120)}\n`;
    if (node.children) node.children.forEach(c => dumpResp(c, indent + '  '));
  };
  (p.response_params || []).forEach(c => dumpResp(c, ''));

  out += `\n## Response Sample\n\n` + '```json\n';
  let rsp = doc.response_sample;
  if (typeof rsp === 'string') rsp = JSON.parse(rsp);
  const js = (rsp || []).find(x => x.type === 'JSON') || { value: '' };
  out += (js.value || '(none)') + '\n```\n';

  // request sample (Java) — shows the real payload shape
  const rs = JSON.parse(doc.request_sample || '[]');
  const java = (rs.find(x => x.type === 'Java') || {}).value || '';
  if (java) out += `\n## Request Sample (Java)\n\n` + '```java\n' + java + '\n```\n';

  fs.writeFileSync(path.join(specDir, name + '.md'), out, 'utf8');
  const nReq = (p.request_params || []).length;
  const nResp = ((p.response_params || []).find(r => r.name === 'response') || {}).children ?
    (p.response_params.find(r => r.name === 'response').children || []).length : 0;
  index += `- ${doc.api_name} | ${doc.method === 1 ? 'POST' : 'GET'} ${doc.path} | req=${nReq} respTop=${nResp} | spec ${out.length}B\n`;
}
fs.writeFileSync(path.join(dir, 'SPECS.md'), index, 'utf8');
console.log(mod, ': wrote', files.length, 'specs, index', index.length, 'B');