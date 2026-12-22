package io.github.liroxlabs.shopee.api.ams.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * One affiliate entry shared by the AMS affiliate list endpoints
 * ({@code v2.ams.get_recommended_affiliate_list},
 * {@code v2.ams.get_managed_affiliate_list} and
 * {@code v2.ams.query_affiliate_list}). Not all fields are always
 * populated.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AffiliateEntry {

    /** The unique key of the affiliate. */
    private Long affiliateId;

    /** Display name of the affiliate. */
    private String affiliateName;

    /** Shopee user name of the affiliate. */
    private String userName;

    /** Portrait URL of the affiliate. */
    private String portraitUrl;

    /** The most popular social media account of the affiliate. */
    private SocialMediaEntry popularSocialMedia;

    /** All social media accounts of the affiliate. */
    private List<SocialMediaEntry> socialMedias;

    /** Number of clicks in the last 30 days. */
    private Long totalClick;

    /** Order range in the last 30 days (lower and upper bound). */
    private List<Long> orderRange;

    /** GMV range in the last 30 days (lower and upper bound). */
    private List<Long> gmvRange;

    /**
     * Golden tick: the affiliate creates high-quality contents with good
     * sales conversion in Shopee Live or Shopee Video.
     */
    private Boolean isOrangeTickKol;

    /** Good sample fulfillment in free samples. */
    private Boolean isGoodFulfillment;

    /** The promote category ids of the affiliate. */
    private List<Long> promoteCategoryIds;

    /** Top popular contents of the affiliate. */
    private List<TopPopularContentEntry> topPopularContents;

    /** Top selling items of the affiliate. */
    private List<TopSellingProductEntry> topSellingProducts;

    /** One social media account of an affiliate. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SocialMediaEntry {

        /** The platform of the social media account. */
        private String platform;

        /** The follower count of the account. */
        private Long followerCount;

        /** Social media name of the account. */
        private String socialMediaUserName;
    }

    /** One popular content (video / livestream) of an affiliate. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TopPopularContentEntry {

        /** The platform of the content, e.g. shopee video / shopee live. */
        private String platform;

        /** The comment count of the content. */
        private Long commentCount;

        /** The like count of the content. */
        private Long likeCount;

        /** The view count of the content. */
        private Long viewCount;

        /** The cover link of the content. */
        private String coverUrl;

        /** The media link of the content. */
        private String mediaUrl;
    }

    /** One top selling item of an affiliate. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TopSellingProductEntry {

        /** The item id of the item. */
        private Long itemId;
    }
}