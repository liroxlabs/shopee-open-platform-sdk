package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import io.github.liroxlabs.shopee.api.globalproduct.model.common.PreOrderEntry;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.global_product.get_global_item_info}: the details
 * of the requested global items.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetGlobalItemInfoResult {

    /** Global item list. */
    private List<GlobalItemEntry> globalItemList;

    /** One global item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class GlobalItemEntry {

        /** Id of the global item. */
        private Long globalItemId;

        /** Name of the global item. */
        private String globalItemName;

        /** Description of the global item. */
        private String description;

        /** Parent SKU of the global item. */
        private String globalItemSku;

        /** Current status of the item (1 = NORMAL). */
        private Integer globalItemStatus;

        /** Creation time (seconds). */
        private Long createTime;

        /** Last update time (seconds). */
        private Long updateTime;

        /** Stock list (absent when the item has models). */
        private List<StockInfoEntry> stockInfo;

        /** Price list (absent when the item has models). */
        private List<PriceInfoEntry> priceInfo;

        /** Image information. */
        private ImageEntry image;

        /** Weight of the global item in KG. */
        private String weight;

        /** Dimension of the global item (CM). */
        private DimensionEntry dimension;

        /** Preorder information. */
        private PreOrderEntry preOrder;

        /** Url of size chart image. */
        private String sizeChart;

        /** Whether the item is second-hand ("NEW" / "USED"). */
        private String condition;

        /** Whether the item contains models. */
        private Boolean hasModel;

        /** Video information. */
        private VideoEntry video;

        /** Id of the category. */
        private Integer categoryId;

        /** Brand information. */
        private BrandEntry brand;

        /** Item attributes. */
        private List<AttributeEntry> attributeList;

        /** New description field. */
        private DescriptionInfoEntry descriptionInfo;

        /** Description type: "normal" or "extended". */
        private String descriptionType;

        /** Whether the item is fulfillment by Shopee. */
        private Boolean isFulfillmentByShopee;

        /** Size chart template id. */
        private Long sizeChartId;

        public GlobalItemEntry() {
        }
    }

    /** One stock location. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class StockInfoEntry {

        /** Stock type. */
        private Integer stockType;

        /** Location id of the stock. */
        private String stockLocationId;

        /** Normal stock quantity. */
        private Integer normalStock;

        /** Reserved stock quantity. */
        private Integer reservedStock;

        public StockInfoEntry() {
        }
    }

    /** One price entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PriceInfoEntry {

        /** Currency code. */
        private String currency;

        /** Original price in the listing currency. */
        private Float originalPrice;

        /** SIP item price. */
        private Float sipItemPrice;

        /** Source of the SIP price: "auto" or "manual". */
        private String sipItemPriceSource;

        public PriceInfoEntry() {
        }
    }

    /** Image information. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ImageEntry {

        /** List of image ids. */
        private List<String> imageIdList;

        /** List of image urls. */
        private List<String> imageUrlList;

        public ImageEntry() {
        }
    }

    /** Dimension (CM). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DimensionEntry {

        /** Package length in CM. */
        private Integer packageLength;

        /** Package width in CM. */
        private Integer packageWidth;

        /** Package height in CM. */
        private Integer packageHeight;

        public DimensionEntry() {
        }
    }

    /** Preorder information. */

    /** Video information. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class VideoEntry {

        /** Url of video. */
        private String videoUrl;

        /** Thumbnail of video. */
        private String thumbnailUrl;

        /** Duration of video. */
        private Integer duration;

        public VideoEntry() {
        }
    }

    /** Brand information. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BrandEntry {

        /** Id of brand. */
        private Long brandId;

        /** Original name of brand. */
        private String originalBrandName;

        public BrandEntry() {
        }
    }

    /** One item attribute. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AttributeEntry {

        /** Id of the attribute. */
        private Integer attributeId;

        /** Name of the attribute. */
        private String originalAttributeName;

        /** Whether the attribute is mandatory. */
        private Boolean isMandatory;

        /** Value list of this attribute. */
        private List<AttributeValueEntry> attributeValueList;

        public AttributeEntry() {
        }

        /** One attribute value. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class AttributeValueEntry {

            /** Id of the value. */
            private Integer valueId;

            /** Value name. */
            private String originalValueName;

            /** Value unit. */
            private String valueUnit;

            public AttributeValueEntry() {
            }
        }
    }

    /** New description field. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DescriptionInfoEntry {

        /** Extended description. */
        private ExtendedDescriptionEntry extendedDescription;

        public DescriptionInfoEntry() {
        }

        /** Extended description content. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class ExtendedDescriptionEntry {

            /** Extended description fields. */
            private List<DescriptionFieldEntry> fieldList;

            public ExtendedDescriptionEntry() {
            }
        }

        /** One extended description field. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class DescriptionFieldEntry {

            /** Field type: "text" or "image". */
            private String fieldType;

            /** Text content. */
            private String text;

            /** Image info. */
            private ImageInfoEntry imageInfo;

            public DescriptionFieldEntry() {
            }
        }

        /** Image reference of an extended description field. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class ImageInfoEntry {

            /** Image id. */
            private String imageId;

            /** Image url. */
            private String imageUrl;

            public ImageInfoEntry() {
            }
        }
    }
}
