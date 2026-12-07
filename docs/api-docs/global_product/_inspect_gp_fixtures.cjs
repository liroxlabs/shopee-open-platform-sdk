// Fixed inspector: extract constants from GlobalProductFixtures.java,
// decode the Java string literal (JSON escaping) -> JSON text -> object,
// and print structural summaries for test assertion writing.
const fs = require('fs');
const path = require('path');

const file = path.resolve(__dirname, '..', '..', '..', 'src', 'test', 'java', 'com', 'lizhibao', 'toolbox', 'shopee', 'api', 'globalproduct', 'GlobalProductFixtures.java');
const t = fs.readFileSync(file, 'utf8');
const re = /public static final String (\w+) =\s*\n(\s*)"((?:[^"\\]|\\.)*)";/g;
const out = {};
let m;
while ((m = re.exec(t)) !== null) out[m[1]] = JSON.parse('"' + m[3] + '"'); // unescape Java literal -> JSON text
const parsed = {};
for (const [k, v] of Object.entries(out)) parsed[k] = JSON.parse(v);
console.log('parsed constants:', Object.keys(parsed).length);

function keys(x) { return x && typeof x === 'object' ? Object.keys(x).join(',') : typeof x; }
function first(arr, i = 0) { return Array.isArray(arr) && arr.length > i ? arr[i] : undefined; }

const N = s => { const k = s.replace('_OK','').toLowerCase() + '_OK'; return k; };

for (const name of Object.keys(parsed).sort()) {
  const body = parsed[name];
  const wrap = 'response' in body ? 'response' : ('data' in body ? 'data' : null);
  const inner = wrap ? body[wrap] : body;
  let extra = '';
  switch (name) {
    case 'GET_CATEGORY_OK': {
      const cats = first(inner);
      extra = ' category[0]: ' + JSON.stringify(cats);
      break;
    }
    case 'GET_BRAND_LIST_OK': {
      const b = first(inner.brand_list || inner.brands);
      extra = ' brand[0]: ' + JSON.stringify(b) + ' pageInfo keys: ' + keys(inner.page_info || inner.pageInfo);
      break;
    }
    case 'GET_ATTRIBUTE_TREE_OK': {
      const at = first(inner);
      extra = ' attr[0] keys: ' + keys(at) + ' name: ' + (at && at.attribute_name);
      break;
    }
    case 'GET_GLOBAL_ITEM_LIST_OK': {
      const it = first(inner.global_item_list);
      extra = ' item[0] keys: ' + keys(it);
      break;
    }
    case 'GET_GLOBAL_ITEM_INFO_OK': {
      const it = first(inner);
      extra = ' item[0] keys: ' + keys(it);
      break;
    }
    case 'GET_GLOBAL_MODEL_LIST_OK': {
      const it = first(inner);
      extra = ' item[0] keys: ' + keys(it);
      const model = it && it.model_list ? first(it.model_list) : undefined;
      extra += model ? ' model[0] keys: ' + keys(model) : '';
      break;
    }
    case 'GET_VARIATIONS_OK': {
      extra = ' data keys: ' + keys(inner);
      const sv = first(inner.standardise_variation_list);
      extra += sv ? ' variation[0] keys: ' + keys(sv) : '';
      break;
    }
    case 'GET_SIZE_CHART_DETAIL_OK': {
      extra = ' keys: ' + keys(inner);
      const table = inner.size_chart_table;
      if (table) extra += ' table row[0] len: ' + (Array.isArray(table) ? table[0].length : '?') + ' col0: ' + JSON.stringify(Array.isArray(table) ? table[0][0] : table[0]);
      break;
    }
    case 'GET_SIZE_CHART_LIST_OK': {
      extra = ' keys: ' + keys(inner) + ' total: ' + inner.total_count + ' list[0] keys: ' + keys(first(inner.size_chart_list));
      break;
    }
    case 'GET_PUBLISH_TASK_RESULT_OK': {
      extra = ' keys: ' + keys(inner) + ' publishStatus: ' + inner.publish_status + ' success: ' + JSON.stringify(first(inner.success)) + ' failed: ' + JSON.stringify(first(inner.failed));
      break;
    }
    case 'GET_PUBLISHABLE_SHOP_OK': {
      const s = first(inner);
      extra = ' shop[0] keys: ' + keys(s);
      break;
    }
    case 'GET_PUBLISHED_LIST_OK': {
      const it = first(inner);
      extra = ' item[0] keys: ' + keys(it);
      break;
    }
    case 'GET_GLOBAL_ITEM_ID_OK': {
      extra = ' keys: ' + keys(inner) + ' map[0]: ' + JSON.stringify(first(inner.item_id_map));
      break;
    }
    case 'DELETE_GLOBAL_ITEM_OK': {
      extra = ' keys: ' + keys(inner) + ' fail[0]: ' + JSON.stringify(first(inner.failure_delete_item));
      break;
    }
    case 'DELETE_GLOBAL_MODEL_OK': {
      extra = ' keys: ' + keys(inner) + ' fail[0]: ' + JSON.stringify(first(inner.failures));
      break;
    }
    case 'ADD_GLOBAL_ITEM_OK': {
      extra = ' global_item_id: ' + inner.global_item_id;
      break;
    }
    case 'UPDATE_GLOBAL_ITEM_OK': {
      extra = ' keys: ' + keys(inner) + ' global_item_id: ' + inner.global_item_id;
      break;
    }
    case 'CREATE_PUBLISH_TASK_OK': {
      extra = ' publish_task_id: ' + inner.publish_task_id;
      break;
    }
    case 'GET_LOCAL_ADJUSTMENT_RATE_OK': {
      extra = ' rate: ' + inner.local_adjustment_rate;
      break;
    }
    case 'SUPPORT_SIZE_CHART_OK': {
      extra = ' keys: ' + keys(inner) + ' support: ' + JSON.stringify(inner);
      break;
    }
    case 'CATEGORY_RECOMMEND_OK': {
      extra = ' keys: ' + keys(inner) + ' ids: ' + JSON.stringify(inner.category_id);
      break;
    }
    case 'GET_RECOMMEND_ATTRIBUTE_OK': {
      extra = ' keys: ' + keys(inner);
      const a = first(inner.attribute_list || inner.attributes);
      extra += a ? ' attr[0] keys: ' + keys(a) : '';
      break;
    }
    case 'GET_SHOP_PUBLISHABLE_STATUS_OK': {
      const s = first(inner);
      extra = ' shop[0] keys: ' + keys(s);
      break;
    }
    case 'SEARCH_GLOBAL_ATTRIBUTE_VALUE_LIST_OK': {
      const v = first(inner.value_list);
      extra = ' value[0]: ' + JSON.stringify(v) + ' pageInfo: ' + JSON.stringify(inner.page_info);
      break;
    }
    case 'GET_GLOBAL_ITEM_LIMIT_OK': {
      extra = ' keys: ' + keys(inner);
      const dts = inner.dts_limit;
      if (dts) extra += ' dts: ' + JSON.stringify(dts).slice(0, 200);
      break;
    }
    default:
      extra = ' keys: ' + keys(inner) + ' sample: ' + JSON.stringify(body).slice(0, 220);
  }
  console.log('=== ' + name + ' wrap: ' + wrap + extra);
}