package io.github.liroxlabs.shopee.api.ads.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.ads.get_recommended_keyword_list}: keywords
 * suggested by Shopee for a product.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetRecommendedKeywordListResult {

    /** Shopee's unique identifier for an item. */
    private Integer itemId;

    /** The keyword the seller typed in the manually add keyword window. */
    private String inputKeyword;

    /** Suggested keywords recommended from the product. */
    private List<SuggestedKeywordEntry> suggestedKeywords;

    /** One suggested keyword. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class SuggestedKeywordEntry {

        /** The keyword value. */
        private String keyword;

        /**
         * How attractive the ad is and its relevance to the keyword; the
         * higher, the higher the quality.
         */
        private Integer qualityScore;

        /** Times the keyword has been searched on Shopee in the last 30 days. */
        private Integer searchVolume;

        /** Bid price suggested by Shopee in local currency. */
        private Double suggestedBid;
    }
}