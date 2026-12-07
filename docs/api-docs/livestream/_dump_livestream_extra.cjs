const fs = require('fs');
const path = require('path');
const dir = __dirname;
for (const f of ['get_item_list.json', 'get_session_detail.json']) {
  const j = JSON.parse(fs.readFileSync(path.join(dir, f), 'utf8'));
  const p = JSON.parse(j.params);
  for (const x of p.request_params || []) {
    if (['page_size', 'offset'].includes(x.name)) {
      console.log(f, x.name, '=>', (x.description || '').replace(/<[^>]+>/g, ''));
    }
  }
  // session detail status enum
  for (const r of p.response_params || []) {
    if (r.name === 'status') {
      console.log('status =>', (r.description || '').replace(/<[^>]+>/g, '').slice(0, 400));
    }
    if (r.children) {
      for (const c of r.children) {
        if (c.name === 'status') {
          console.log('response.status =>', (c.description || '').replace(/<[^>]+>/g, '').slice(0, 400));
        }
      }
    }
  }
}