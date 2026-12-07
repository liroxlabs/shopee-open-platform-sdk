package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.product.model.common.DimensionEntry;
import io.github.liroxlabs.shopee.api.product.model.common.ImagesEntry;
import io.github.liroxlabs.shopee.api.product.model.common.PreOrderEntry;

/**
 * Result of {@code v2.product.update_item}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateItemResult {

    /** Item description. */
    private String description;

    /** Item weight in KG. */
    private Double weight;

    /** Pre order setting. */
    private PreOrderEntry preOrder;

    /** Item name. */
    private String itemName;

    /** Item status. */
    private String itemStatus;

    /** Item images. */
    private ImagesEntry images;

    /** Logistic settings. */
    private List<LogisticEntry> logisticInfo;

    /** Item ID. */
    private Long itemId;

    /** Category ID. */
    private Long categoryId;

    /** Item dimension. */
    private DimensionEntry dimension;

    /** Item condition: NEW or USED. */
    private String condition;

    /** Brand of the item. */
    private BrandEntry brand;

    /** Dangerous product flag (ID/MY local sellers only). */
    private Integer itemDangerous;

    /** Complaint policy (local PL sellers only). */
    private ComplaintPolicyEntry complaintPolicy;

    /** Extended description info (only for extended description items). */
    private GetItemBaseInfoResult.DescriptionInfo descriptionInfo;

    /** Description type: normal or extended. */
    private String descriptionType;

    /** Pre order setting. */

    /** Item images. */

    /** One logistic channel (update_item shape: estimated fee + name). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class LogisticEntry {

        private Double estimatedShippingFee;

        private String logisticName;

        private Boolean enabled;

        private Long logisticId;

        private Boolean isFree;
    }

    /** Item dimension. */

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

        private String additionalInformation;
    }
}
