const fs = require('fs');
const path = require('path');
const dir = path.resolve(__dirname, '..', '..', '..', 'src', 'main', 'java', 'com', 'lizhibao', 'toolbox', 'shopee', 'api', 'globalproduct', 'model', 'request');
for (const f of fs.readdirSync(dir).sort()) {
  const t = fs.readFileSync(path.join(dir, f), 'utf8');
  if (!/class (PreOrderEntry|DimensionEntry|ImageInfoEntry|BrandEntry|AttributeEntry|AttributeValueEntry|SellerStockEntry|SizeChartInfoEntry|GlobalModelEntry|UpdateGlobalModelEntry|PriceEntry|ModelStockEntry|ShopSyncEntry|ModelTierEntry|StandardiseTierVariationEntry|StandardiseOptionEntry|PublishItemEntry|DescriptionInfoEntry|ExtendedDescriptionEntry|DescriptionFieldEntry|ImageIdEntry)\b/.test(t)) continue;
  console.log('### ' + f);
  // fields
  for (const m of t.matchAll(/private (?:final )?([A-Za-z0-9_<>, ]+) (\w+);/g)) {
    console.log('  field: ' + m[1].trim() + ' ' + m[2]);
  }
  // builder methods
  for (const m of t.matchAll(/public Builder (\w+)\(([^)]*)\)/g)) {
    console.log('  builder: ' + m[1] + '(' + m[2] + ')');
  }
  // static factories
  for (const m of t.matchAll(/public static \w+ of\(([^)]*)\)/g)) {
    console.log('  static: of(' + m[1] + ')');
  }
  console.log();
}