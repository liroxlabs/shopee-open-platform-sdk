const fs = require('fs');
const path = require('path');
const dir = path.resolve(__dirname, '..', '..', '..', 'src', 'main', 'java', 'com', 'lizhibao', 'toolbox', 'shopee', 'api', 'globalproduct', 'model', 'request');
const want = new Set(['PreOrderEntry','DimensionEntry','ImageInfoEntry','BrandEntry','AttributeEntry','AttributeValueEntry','SellerStockEntry','SizeChartInfoEntry','GlobalModelEntry','UpdateGlobalModelEntry','PriceEntry','ModelStockEntry','ShopSyncEntry','ModelTierEntry','StandardiseTierVariationEntry','StandardiseOptionEntry','PublishItemEntry','PublishModelEntry','ItemPreOrderEntry','LogisticEntry','DescriptionInfoEntry','ExtendedDescriptionEntry','DescriptionFieldEntry','ImageIdEntry']);
for (const f of fs.readdirSync(dir).sort()) {
  const t = fs.readFileSync(path.join(dir, f), 'utf8');
  const cm = t.match(/public class (\w+)/);
  if (!cm || !want.has(cm[1])) continue;
  console.log('### ' + cm[1] + '  (' + f + ')');
  // class-level annotations
  const ann = t.match(/@([A-Za-z]+)(\([^)]*\))?(?=[\r\n]*\s*(?:@|public|class|final|private))/g);
  // static factory methods
  const stat = t.match(/public static [\w<>,. ?]+ [\w]+\(([^)]*)\)/g) || [];
  const hasBuilder = /public static Builder builder\(\)/.test(t);
  const hasBuilder2 = /public static final class Builder/.test(t);
  console.log('  builder(): ' + (hasBuilder || hasBuilder2));
  for (const s of stat) console.log('  static: ' + s.replace(/\s+/g, ' '));
  // inner class names
  for (const m of t.matchAll(/public static final class (\w+)/g)) console.log('  inner: ' + m[1]);
  console.log();
}