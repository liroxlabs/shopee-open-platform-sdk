package io.github.liroxlabs.shopee.api.chat.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * The {@code content} object of a sellerchat message.
 *
 * <p>Only the fields most commonly used are modeled explicitly; the docs
 * list dozens more type-specific fields (FAQ cards, bundle deals,
 * flash sale items, chatbot payloads, ...). Unknown fields are ignored by
 * the JSON mapper, so richer payloads parse safely.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class MessageContentEntry {

    /** Text; returned for text and several FAQ message types. */
    private String text;

    /** Machine translation of a text message. */
    private TranslationEntry translation;

    /** Image/webview url. */
    private String url;

    /** Image crop height (image/video/image_with_text). */
    private Integer thumbHeight;

    /** Image crop width (image/video/image_with_text). */
    private Integer thumbWidth;

    /** Image file service id. */
    private Long fileServerId;

    /** Shop id (offer/item/order/voucher/... messages). */
    private Long shopId;

    /** Offer id (offer messages). */
    private Long offerId;

    /** Product id (offer messages). */
    private Long productId;

    /** Tax value (offer messages). */
    private String taxValue;

    /** Price before tax (offer messages). */
    private String priceBeforeTax;

    /** Whether tax is applicable (offer messages). */
    private Boolean taxApplicable;

    /** Sticker id (sticker messages). */
    private String stickerId;

    /** Sticker package id (sticker messages). */
    private String stickerPackageId;

    /** Order serial number (order messages). */
    private String orderSn;

    /** Item id (item messages). */
    private Long itemId;

    /** Notification text from the sender's perspective. */
    private String notificationForSender;

    /** Notification text from the receiver's perspective. */
    private String notificationForReceiver;

    /** Notification type: close, join, move or auto_close. */
    private String notificationType;

    /** User id (FAQ messages). */
    private Long userId;

    /** FAQ id (FAQ messages). */
    private Long faqId;

    /** Question id (FAQ messages). */
    private Integer questionId;

    /** Pass-through data (FAQ/chatbot messages). */
    private String passThroughData;

    /** Product information (item_list / shop_category messages). */
    private List<ChatProductInfoEntry> chatProductInfos;

    /** Collection id (shop_category messages). */
    private Long collectionId;

    /** Category title (shop_category messages). */
    private String categoryTitle;

    /** Category image url (shop_category messages). */
    private String categoryImageUrl;

    /** Voucher id (voucher messages). */
    private String voucherId;

    /** Voucher code (voucher messages). */
    private String voucherCode;

    /** Feed story id (feed_story messages). */
    private String feedStoryId;

    /** Creator id (feed_story messages). */
    private Long creatorId;

    /** Cart items (shopping_cart messages). */
    private List<CartItemEntry> cartItems;

    /** Cart item count (shopping_cart messages). */
    private Integer count;

    /** Item id list (unrated_order_reminder messages). */
    private List<Long> items;

    /** Order id (shopping_cart / unrated_order_reminder messages). */
    private Long orderId;

    /** Chat assistant greeting (FAQ messages). */
    private String opening;

    /** Whether feedback was sent (faq_feedback_prompt). */
    private Boolean feedbackSent;

    /** Bundle deal id. */
    private String bundleDealId;

    /** Promotion start time (bundle_deal/flash_sale/add_on_deal). */
    private Long startTime;

    /** Promotion end time (bundle_deal/flash_sale/add_on_deal). */
    private Long endTime;

    /** Promotion name (bundle_deal/flash_sale/add_on_deal). */
    private String name;

    /** Promotion type (bundle_deal/flash_sale/add_on_deal). */
    private Integer type;

    /** Video url (video messages). */
    private String videoUrl;

    /** Video duration in seconds (video messages). */
    private Integer durationSeconds;

    /** Flash sale id. */
    private String flashSaleId;

    /** Min price (flash sale). */
    private Integer minPrice;

    /** Max price (flash sale). */
    private Integer maxPrice;

    /** Shop name (flash sale). */
    private String shopName;

    /** User name (flash sale). */
    private String userName;

    /** Title (option_pack / image_with_text). */
    private String title;

    /** Whether to trigger a live agent (selected_option). */
    private Boolean requestLiveAgent;

    /** Payload (option_pack / selected_option). */
    private String payload;

    /** Add-on deal id. */
    private Long addOnDealId;

    /** Landing page url (add_on_deal). */
    private String landingPageUrl;

    /** Image url (image_with_text / sticker). */
    private String imageUrl;

    /** Caption (image_with_text). */
    private String caption;

    /** Link url (image_with_text). */
    private String linkUrl;

    /** Rating card id (rating_card messages). */
    private String cardId;

    /** Chatbot interaction type (faq_bot_* messages). */
    private Integer interactionType;

    /** Chatbot data (faq_bot_* messages). */
    private String botData;

    /** Preview text (faq_bot_response). */
    private String previewText;

    /** Message id list of a bundle message. */
    private List<String> messages;

    /** Whether the bundle message was replied by the Shopee chatbot. */
    private Boolean shopChatBotReplied;

    /** Machine translation block. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TranslationEntry {

        private String text;

        /** shopee or google. */
        private String source;

        private String targetLanguage;

        private String sourceLanguage;
    }

    /** One product in an item_list / shop_category message. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ChatProductInfoEntry {

        private Long itemId;

        private Long shopId;

        private String name;

        private String thumbUrl;

        private String price;

        private Integer quantity;

        private Long snapShopId;

        private String modelName;

        private String priceBeforeDiscount;

        private Integer status;
    }

    /** One item of a shopping_cart message. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CartItemEntry {

        private Long itemId;

        private Long modelId;

        private Long groupId;

        private Integer quantity;
    }
}