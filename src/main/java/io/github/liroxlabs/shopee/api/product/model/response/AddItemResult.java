package io.github.liroxlabs.shopee.api.product.model.response;

import io.github.liroxlabs.shopee.api.product.model.common.AttributeValueEntry;
import io.github.liroxlabs.shopee.api.product.model.common.DimensionEntry;
import io.github.liroxlabs.shopee.api.product.model.common.ImagesEntry;
import io.github.liroxlabs.shopee.api.product.model.common.PreOrderEntry;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.product.add_item}.
 *
 * <p>The endpoint returns the created item (not a task id). The doc
 * parameter tree names the attribute array {@code attribute}, but the
 * official response sample uses {@code attributes} (samples win).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddItemResult {

    /** Description of the item. */
    private String description;

    /** Weight of the item in KG. */
    private Double weight;

    /** Pre order setting. */
    private PreOrderEntry preOrder;

    /** Item name. */
    private String itemName;

    /** Item images. */
    private ImagesEntry images;

    /** Item status. */
    private String itemStatus;

    /** Item price info. */
    private PriceInfoEntry priceInfo;

    /** Logistic settings. */
    private List<LogisticEntry> logisticInfo;

    /** Item ID. */
    private Long itemId;

    /** Item attributes (wire key: attributes). */
    private List<AttributeEntry> attributes;

    /** Category ID. */
    private Long categoryId;

    /** Item dimension. */
    private DimensionEntry dimension;

    /** Item condition: NEW or USED. */
    private String condition;

    /** Item videos. */
    private List<VideoEntry> videoInfo;

    /** Wholesale settings. */
    private List<WholesaleEntry> wholesale;

    /** Brand of the item. */
    private BrandEntry brand;

    /** Dangerous product flag (ID/MY local sellers only). */
    private Integer itemDangerous;

    /** Extended description info (only for extended description items). */
    private GetItemBaseInfoResult.DescriptionInfo descriptionInfo;

    /** Description type: normal or extended. */
    private String descriptionType;

    /** Complaint policy (local PL sellers only). */
    private ComplaintPolicyEntry complaintPolicy;

    /** Seller stock. */
    private List<SellerStockEntry> sellerStock;

    /** Pre order setting. */

    /** Item images. */

    /** Item price info. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PriceInfoEntry {

        private Double currentPrice;

        private Double originalPrice;
    }

    /** One logistic channel setting. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class LogisticEntry {

        private Integer sizeId;

        private Double shippingFee;

        private Boolean enabled;

        private Long logisticId;

        private Boolean isFree;
    }

    /** One item attribute. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AttributeEntry {

        private Long attributeId;

        private List<AttributeValueEntry> attributeValueList;
    }

    /** One attribute value. */

    /** Item dimension. */

    /** One item video. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class VideoEntry {

        private String videoUrl;

        private String thumbnailUrl;

        private Integer duration;
    }

    /** One wholesale tier. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class WholesaleEntry {

        private Integer minCount;

        private Integer maxCount;

        private Double unitPrice;
    }

    /** Brand of the item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BrandEntry {

        private Long brandId;

        private String originalBrandName;
    }

    /** Complaint policy. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ComplaintPolicyEntry {

        private String warrantyTime;

        private Boolean excludeEntrepreneurWarranty;

        private Long complaintAddressId;

        private String additionalInformation;
    }

    /** One seller stock entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SellerStockEntry {

        private String locationId;

        private Integer stock;
    }
}
