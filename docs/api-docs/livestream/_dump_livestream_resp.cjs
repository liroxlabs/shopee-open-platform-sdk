const fs = require('fs');
const path = require('path');
const dir = __dirname;
function tree(nodes, depth) {
  for (const n of nodes || []) {
    console.log('  '.repeat(depth) + n.name + ' (' + n.type + ')');
    if (n.children) tree(n.children, depth + 1);
  }
}
const files = ['create_session.json', 'post_comment.json', 'upload_image.json', 'get_item_count.json', 'get_item_list.json', 'get_item_set_item_list.json', 'get_item_set_list.json', 'get_latest_comment_list.json', 'get_like_item_list.json', 'get_recent_item_list.json', 'get_session_detail.json', 'get_session_item_metric.json', 'get_session_metric.json', 'get_show_item.json'];
for (const f of files) {
  const j = JSON.parse(fs.readFileSync(path.join(dir, f), 'utf8'));
  const p = JSON.parse(j.params);
  console.log('== ' + j.api_name);
  tree(p.response_params || [], 1);
}