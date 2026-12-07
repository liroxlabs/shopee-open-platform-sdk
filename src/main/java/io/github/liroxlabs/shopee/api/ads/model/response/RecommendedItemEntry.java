package io.github.liroxlabs.shopee.api.ads.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One entry of the {@code v2.ads.get_recommended_item_list} response array:
 * a recommended item with its ads eligibility status.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class RecommendedItemEntry {

    /** Recommended SKU's item id. */
    private Integer itemId;

    /**
     * Status of the item, so the seller can tell whether the item is
     * eligible for ads, e.g. {@code blocked}.
     */
    private List<String> itemStatusList;

    /**
     * Tags belonging to the item, ordered best selling &gt; best ROI &gt;
     * top search.
     */
    private List<String> skuTagList;

    /**
     * Current ads on this item, e.g. {@code search ads},
     * {@code discovery ads}.
     */
    private List<String> ongoingAdTypeList;
}