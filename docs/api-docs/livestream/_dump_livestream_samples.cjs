const fs = require('fs');
const path = require('path');
const dir = __dirname;
const interesting = ['create_session', 'get_item_count', 'get_item_list', 'get_item_set_list', 'get_latest_comment_list', 'get_like_item_list', 'get_session_detail', 'get_session_item_metric', 'get_session_metric', 'get_show_item', 'upload_image', 'post_comment'];
for (const f of interesting) {
  const j = JSON.parse(fs.readFileSync(path.join(dir, f + '.json'), 'utf8'));
  const arr = JSON.parse(j.response_sample);
  let raw = arr[0].value
    .replace(/"error":\s*"-"/g, '"error":""')
    .replace(/"message":\s*"-"/g, '"message":""')
    .replace(/"warning":\s*"-"/g, '"warning":""');
  const obj = JSON.parse(raw);
  console.log('== ' + f);
  console.log(JSON.stringify(obj.response ?? '(no response key)'));
}