package io.github.liroxlabs.shopee.api.chat;

import io.github.liroxlabs.shopee.api.chat.model.request.DeleteConversationRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.DeleteMessageRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.GetConversationListRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.GetCsatMsgDetailsRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.GetMessageRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.GetOneConversationRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.GetUnreadConversationCountRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.GetVideoUploadResultRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.MuteConversationRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.PinConversationRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.ReadConversationRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.SendMessageRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.SendAutoreplyMessageRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.UnmuteConversationRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.UnpinConversationRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.UnreadConversationRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.UploadImageRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.UploadVideoRequest;
import io.github.liroxlabs.shopee.api.chat.model.response.GetConversationListResult;
import io.github.liroxlabs.shopee.api.chat.model.response.GetCsatMsgDetailsResult;
import io.github.liroxlabs.shopee.api.chat.model.response.GetMessageResult;
import io.github.liroxlabs.shopee.api.chat.model.response.GetOneConversationResult;
import io.github.liroxlabs.shopee.api.chat.model.response.GetUnreadConversationCountResult;
import io.github.liroxlabs.shopee.api.chat.model.response.GetVideoUploadResultResult;
import io.github.liroxlabs.shopee.api.chat.model.response.SendMessageResult;
import io.github.liroxlabs.shopee.api.chat.model.response.SendAutoreplyMessageResult;
import io.github.liroxlabs.shopee.api.chat.model.response.UploadImageResult;
import io.github.liroxlabs.shopee.api.chat.model.response.UploadVideoResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.sellerchat.*} (Chat) endpoints of the Shopee
 * Open Platform.
 *
 * <p>Every method is available in three overloads:
 * <ol>
 *   <li>{@code (…, long shopId, String accessToken)} - explicit token,</li>
 *   <li>{@code (…, long shopId)} - token resolved from the
 *       {@code ShopRegistry},</li>
 *   <li>{@code (…, String shopAlias)} - shop resolved from the
 *       {@code ShopRegistry} by alias.</li>
 * </ol>
 *
 * <p>Implements the following 18 endpoints:
 * <ul>
 *   <li>{@code v2.sellerchat.get_message}</li>
 *   <li>{@code v2.sellerchat.send_message}</li>
 *   <li>{@code v2.sellerchat.get_conversation_list}</li>
 *   <li>{@code v2.sellerchat.get_one_conversation}</li>
 *   <li>{@code v2.sellerchat.delete_conversation}</li>
 *   <li>{@code v2.sellerchat.get_unread_conversation_count}</li>
 *   <li>{@code v2.sellerchat.pin_conversation}</li>
 *   <li>{@code v2.sellerchat.unpin_conversation}</li>
 *   <li>{@code v2.sellerchat.read_conversation}</li>
 *   <li>{@code v2.sellerchat.unread_conversation}</li>
 *   <li>{@code v2.sellerchat.upload_image}</li>
 *   <li>{@code v2.sellerchat.send_autoreply_message}</li>
 *   <li>{@code v2.sellerchat.mute_conversation}</li>
 *   <li>{@code v2.sellerchat.unmute_conversation}</li>
 *   <li>{@code v2.sellerchat.delete_message}</li>
 *   <li>{@code v2.sellerchat.upload_video}</li>
 *   <li>{@code v2.sellerchat.get_video_upload_result}</li>
 *   <li>{@code v2.sellerchat.get_csat_msg_details}</li>
 * </ul>
 */
public class ShopeeChatApi {

    private static final String PATH_GET_MESSAGE = "/api/v2/sellerchat/get_message";
    private static final String PATH_SEND_MESSAGE = "/api/v2/sellerchat/send_message";
    private static final String PATH_GET_CONVERSATION_LIST =
            "/api/v2/sellerchat/get_conversation_list";
    private static final String PATH_GET_ONE_CONVERSATION =
            "/api/v2/sellerchat/get_one_conversation";
    private static final String PATH_DELETE_CONVERSATION =
            "/api/v2/sellerchat/delete_conversation";
    private static final String PATH_GET_UNREAD_CONVERSATION_COUNT =
            "/api/v2/sellerchat/get_unread_conversation_count";
    private static final String PATH_PIN_CONVERSATION = "/api/v2/sellerchat/pin_conversation";
    private static final String PATH_UNPIN_CONVERSATION =
            "/api/v2/sellerchat/unpin_conversation";
    private static final String PATH_READ_CONVERSATION =
            "/api/v2/sellerchat/read_conversation";
    private static final String PATH_UNREAD_CONVERSATION =
            "/api/v2/sellerchat/unread_conversation";
    private static final String PATH_UPLOAD_IMAGE = "/api/v2/sellerchat/upload_image";
    private static final String PATH_SEND_AUTOREPLY_MESSAGE =
            "/api/v2/sellerchat/send_autoreply_message";
    private static final String PATH_MUTE_CONVERSATION = "/api/v2/sellerchat/mute_conversation";
    private static final String PATH_UNMUTE_CONVERSATION =
            "/api/v2/sellerchat/unmute_conversation";
    private static final String PATH_DELETE_MESSAGE = "/api/v2/sellerchat/delete_message";
    private static final String PATH_UPLOAD_VIDEO = "/api/v2/sellerchat/upload_video";
    private static final String PATH_GET_VIDEO_UPLOAD_RESULT =
            "/api/v2/sellerchat/get_video_upload_result";
    private static final String PATH_GET_CSAT_MSG_DETAILS =
            "/api/v2/sellerchat/get_csat_msg_details";

    private final ShopeeClient client;

    public ShopeeChatApi(ShopeeClient client) {
        if (client == null) {
            throw new IllegalArgumentException("client is required");
        }
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.sellerchat.get_message
    // ------------------------------------------------------------------

    /** Get the messages of a conversation (explicit access token). */
    public ShopeeApiResponse<GetMessageResult> getMessage(GetMessageRequest request,
                                                          long shopId, String accessToken) {
        return getMessage(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the messages of a conversation; shop resolved by shopId. */
    public ShopeeApiResponse<GetMessageResult> getMessage(GetMessageRequest request,
                                                          long shopId) {
        return getMessage(request, client.registry().target(shopId));
    }

    /** Get the messages of a conversation; shop resolved by alias. */
    public ShopeeApiResponse<GetMessageResult> getMessage(GetMessageRequest request,
                                                          String shopAlias) {
        return getMessage(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetMessageResult> getMessage(GetMessageRequest request,
                                                           ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_MESSAGE).apiType(ApiType.SHOP)
                .method(io.github.liroxlabs.shopee.core.request.HttpMethod.GET)
                .scopeId(target.getScopeId())
                .queryParams(request.toQueryParams())
                .queryParamsMulti(request.toQueryParamsMulti())
                .build();
        return client.execute(target, apiRequest, GetMessageResult.class);
    }

    // ------------------------------------------------------------------
    // v2.sellerchat.send_message
    // ------------------------------------------------------------------

    /** Send a message (explicit access token). */
    public ShopeeApiResponse<SendMessageResult> sendMessage(SendMessageRequest request,
                                                            long shopId, String accessToken) {
        return sendMessage(request, ShopTarget.of(shopId, accessToken));
    }

    /** Send a message; shop resolved by shopId. */
    public ShopeeApiResponse<SendMessageResult> sendMessage(SendMessageRequest request,
                                                            long shopId) {
        return sendMessage(request, client.registry().target(shopId));
    }

    /** Send a message; shop resolved by alias. */
    public ShopeeApiResponse<SendMessageResult> sendMessage(SendMessageRequest request,
                                                            String shopAlias) {
        return sendMessage(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<SendMessageResult> sendMessage(SendMessageRequest request,
                                                             ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SEND_MESSAGE, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, SendMessageResult.class);
    }

    // ------------------------------------------------------------------
    // v2.sellerchat.get_conversation_list
    // ------------------------------------------------------------------

    /** List the shop's conversations (explicit access token). */
    public ShopeeApiResponse<GetConversationListResult> getConversationList(
            GetConversationListRequest request, long shopId, String accessToken) {
        return getConversationList(request, ShopTarget.of(shopId, accessToken));
    }

    /** List the shop's conversations; shop resolved by shopId. */
    public ShopeeApiResponse<GetConversationListResult> getConversationList(
            GetConversationListRequest request, long shopId) {
        return getConversationList(request, client.registry().target(shopId));
    }

    /** List the shop's conversations; shop resolved by alias. */
    public ShopeeApiResponse<GetConversationListResult> getConversationList(
            GetConversationListRequest request, String shopAlias) {
        return getConversationList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetConversationListResult> getConversationList(
            GetConversationListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_CONVERSATION_LIST,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetConversationListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.sellerchat.get_one_conversation
    // ------------------------------------------------------------------

    /** Get one conversation (explicit access token). */
    public ShopeeApiResponse<GetOneConversationResult> getOneConversation(
            GetOneConversationRequest request, long shopId, String accessToken) {
        return getOneConversation(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get one conversation; shop resolved by shopId. */
    public ShopeeApiResponse<GetOneConversationResult> getOneConversation(
            GetOneConversationRequest request, long shopId) {
        return getOneConversation(request, client.registry().target(shopId));
    }

    /** Get one conversation; shop resolved by alias. */
    public ShopeeApiResponse<GetOneConversationResult> getOneConversation(
            GetOneConversationRequest request, String shopAlias) {
        return getOneConversation(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetOneConversationResult> getOneConversation(
            GetOneConversationRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ONE_CONVERSATION,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetOneConversationResult.class);
    }

    // ------------------------------------------------------------------
    // v2.sellerchat.delete_conversation
    // ------------------------------------------------------------------

    /** Delete a conversation (explicit access token). */
    public ShopeeApiResponse<Void> deleteConversation(DeleteConversationRequest request,
                                                      long shopId, String accessToken) {
        return deleteConversation(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete a conversation; shop resolved by shopId. */
    public ShopeeApiResponse<Void> deleteConversation(DeleteConversationRequest request,
                                                      long shopId) {
        return deleteConversation(request, client.registry().target(shopId));
    }

    /** Delete a conversation; shop resolved by alias. */
    public ShopeeApiResponse<Void> deleteConversation(DeleteConversationRequest request,
                                                      String shopAlias) {
        return deleteConversation(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> deleteConversation(DeleteConversationRequest request,
                                                       ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE_CONVERSATION,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.sellerchat.get_unread_conversation_count
    // ------------------------------------------------------------------

    /** Get the total unread conversation count (explicit access token). */
    public ShopeeApiResponse<GetUnreadConversationCountResult> getUnreadConversationCount(
            GetUnreadConversationCountRequest request, long shopId, String accessToken) {
        return getUnreadConversationCount(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the total unread conversation count; shop resolved by shopId. */
    public ShopeeApiResponse<GetUnreadConversationCountResult> getUnreadConversationCount(
            GetUnreadConversationCountRequest request, long shopId) {
        return getUnreadConversationCount(request, client.registry().target(shopId));
    }

    /** Get the total unread conversation count; shop resolved by alias. */
    public ShopeeApiResponse<GetUnreadConversationCountResult> getUnreadConversationCount(
            GetUnreadConversationCountRequest request, String shopAlias) {
        return getUnreadConversationCount(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetUnreadConversationCountResult> getUnreadConversationCount(
            GetUnreadConversationCountRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_UNREAD_CONVERSATION_COUNT,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetUnreadConversationCountResult.class);
    }

    // ------------------------------------------------------------------
    // v2.sellerchat.pin_conversation
    // ------------------------------------------------------------------

    /** Pin a conversation (explicit access token). */
    public ShopeeApiResponse<Void> pinConversation(PinConversationRequest request,
                                                   long shopId, String accessToken) {
        return pinConversation(request, ShopTarget.of(shopId, accessToken));
    }

    /** Pin a conversation; shop resolved by shopId. */
    public ShopeeApiResponse<Void> pinConversation(PinConversationRequest request,
                                                   long shopId) {
        return pinConversation(request, client.registry().target(shopId));
    }

    /** Pin a conversation; shop resolved by alias. */
    public ShopeeApiResponse<Void> pinConversation(PinConversationRequest request,
                                                   String shopAlias) {
        return pinConversation(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> pinConversation(PinConversationRequest request,
                                                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_PIN_CONVERSATION, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.sellerchat.unpin_conversation
    // ------------------------------------------------------------------

    /** Unpin a conversation (explicit access token). */
    public ShopeeApiResponse<Void> unpinConversation(UnpinConversationRequest request,
                                                     long shopId, String accessToken) {
        return unpinConversation(request, ShopTarget.of(shopId, accessToken));
    }

    /** Unpin a conversation; shop resolved by shopId. */
    public ShopeeApiResponse<Void> unpinConversation(UnpinConversationRequest request,
                                                     long shopId) {
        return unpinConversation(request, client.registry().target(shopId));
    }

    /** Unpin a conversation; shop resolved by alias. */
    public ShopeeApiResponse<Void> unpinConversation(UnpinConversationRequest request,
                                                     String shopAlias) {
        return unpinConversation(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> unpinConversation(UnpinConversationRequest request,
                                                      ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UNPIN_CONVERSATION,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.sellerchat.read_conversation
    // ------------------------------------------------------------------

    /** Mark a conversation as read (explicit access token). */
    public ShopeeApiResponse<Void> readConversation(ReadConversationRequest request,
                                                    long shopId, String accessToken) {
        return readConversation(request, ShopTarget.of(shopId, accessToken));
    }

    /** Mark a conversation as read; shop resolved by shopId. */
    public ShopeeApiResponse<Void> readConversation(ReadConversationRequest request,
                                                    long shopId) {
        return readConversation(request, client.registry().target(shopId));
    }

    /** Mark a conversation as read; shop resolved by alias. */
    public ShopeeApiResponse<Void> readConversation(ReadConversationRequest request,
                                                    String shopAlias) {
        return readConversation(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> readConversation(ReadConversationRequest request,
                                                     ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_READ_CONVERSATION, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.sellerchat.unread_conversation
    // ------------------------------------------------------------------

    /** Mark a conversation as unread (explicit access token). */
    public ShopeeApiResponse<Void> unreadConversation(UnreadConversationRequest request,
                                                      long shopId, String accessToken) {
        return unreadConversation(request, ShopTarget.of(shopId, accessToken));
    }

    /** Mark a conversation as unread; shop resolved by shopId. */
    public ShopeeApiResponse<Void> unreadConversation(UnreadConversationRequest request,
                                                      long shopId) {
        return unreadConversation(request, client.registry().target(shopId));
    }

    /** Mark a conversation as unread; shop resolved by alias. */
    public ShopeeApiResponse<Void> unreadConversation(UnreadConversationRequest request,
                                                      String shopAlias) {
        return unreadConversation(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> unreadConversation(UnreadConversationRequest request,
                                                       ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UNREAD_CONVERSATION,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.sellerchat.upload_image
    // ------------------------------------------------------------------

    /** Upload an image for chat (explicit access token, multipart). */
    public ShopeeApiResponse<UploadImageResult> uploadImage(UploadImageRequest request,
                                                            long shopId, String accessToken) {
        return uploadImage(request, ShopTarget.of(shopId, accessToken));
    }

    /** Upload an image for chat; shop resolved by shopId. */
    public ShopeeApiResponse<UploadImageResult> uploadImage(UploadImageRequest request,
                                                            long shopId) {
        return uploadImage(request, client.registry().target(shopId));
    }

    /** Upload an image for chat; shop resolved by alias. */
    public ShopeeApiResponse<UploadImageResult> uploadImage(UploadImageRequest request,
                                                            String shopAlias) {
        return uploadImage(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UploadImageResult> uploadImage(UploadImageRequest request,
                                                             ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_UPLOAD_IMAGE).apiType(ApiType.SHOP)
                .method(io.github.liroxlabs.shopee.core.request.HttpMethod.POST)
                .scopeId(target.getScopeId())
                .multipart(request.toMultipart())
                .build();
        return client.execute(target, apiRequest, UploadImageResult.class);
    }

    // ------------------------------------------------------------------
    // v2.sellerchat.send_autoreply_message
    // ------------------------------------------------------------------

    /** Send an autoreply message (explicit access token). */
    public ShopeeApiResponse<SendAutoreplyMessageResult> sendAutoreplyMessage(
            SendAutoreplyMessageRequest request, long shopId, String accessToken) {
        return sendAutoreplyMessage(request, ShopTarget.of(shopId, accessToken));
    }

    /** Send an autoreply message; shop resolved by shopId. */
    public ShopeeApiResponse<SendAutoreplyMessageResult> sendAutoreplyMessage(
            SendAutoreplyMessageRequest request, long shopId) {
        return sendAutoreplyMessage(request, client.registry().target(shopId));
    }

    /** Send an autoreply message; shop resolved by alias. */
    public ShopeeApiResponse<SendAutoreplyMessageResult> sendAutoreplyMessage(
            SendAutoreplyMessageRequest request, String shopAlias) {
        return sendAutoreplyMessage(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<SendAutoreplyMessageResult> sendAutoreplyMessage(
            SendAutoreplyMessageRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SEND_AUTOREPLY_MESSAGE,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, SendAutoreplyMessageResult.class);
    }

    // ------------------------------------------------------------------
    // v2.sellerchat.mute_conversation
    // ------------------------------------------------------------------

    /** Mute a conversation (explicit access token). */
    public ShopeeApiResponse<Void> muteConversation(MuteConversationRequest request,
                                                    long shopId, String accessToken) {
        return muteConversation(request, ShopTarget.of(shopId, accessToken));
    }

    /** Mute a conversation; shop resolved by shopId. */
    public ShopeeApiResponse<Void> muteConversation(MuteConversationRequest request,
                                                    long shopId) {
        return muteConversation(request, client.registry().target(shopId));
    }

    /** Mute a conversation; shop resolved by alias. */
    public ShopeeApiResponse<Void> muteConversation(MuteConversationRequest request,
                                                    String shopAlias) {
        return muteConversation(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> muteConversation(MuteConversationRequest request,
                                                     ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_MUTE_CONVERSATION, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.sellerchat.unmute_conversation
    // ------------------------------------------------------------------

    /** Unmute a conversation (explicit access token). */
    public ShopeeApiResponse<Void> unmuteConversation(UnmuteConversationRequest request,
                                                      long shopId, String accessToken) {
        return unmuteConversation(request, ShopTarget.of(shopId, accessToken));
    }

    /** Unmute a conversation; shop resolved by shopId. */
    public ShopeeApiResponse<Void> unmuteConversation(UnmuteConversationRequest request,
                                                      long shopId) {
        return unmuteConversation(request, client.registry().target(shopId));
    }

    /** Unmute a conversation; shop resolved by alias. */
    public ShopeeApiResponse<Void> unmuteConversation(UnmuteConversationRequest request,
                                                      String shopAlias) {
        return unmuteConversation(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> unmuteConversation(UnmuteConversationRequest request,
                                                       ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UNMUTE_CONVERSATION,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.sellerchat.delete_message
    // ------------------------------------------------------------------

    /** Recall a message (explicit access token). */
    public ShopeeApiResponse<Void> deleteMessage(DeleteMessageRequest request,
                                                 long shopId, String accessToken) {
        return deleteMessage(request, ShopTarget.of(shopId, accessToken));
    }

    /** Recall a message; shop resolved by shopId. */
    public ShopeeApiResponse<Void> deleteMessage(DeleteMessageRequest request, long shopId) {
        return deleteMessage(request, client.registry().target(shopId));
    }

    /** Recall a message; shop resolved by alias. */
    public ShopeeApiResponse<Void> deleteMessage(DeleteMessageRequest request,
                                                 String shopAlias) {
        return deleteMessage(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> deleteMessage(DeleteMessageRequest request,
                                                  ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE_MESSAGE, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.sellerchat.upload_video
    // ------------------------------------------------------------------

    /** Upload a video for chat (explicit access token, multipart). */
    public ShopeeApiResponse<UploadVideoResult> uploadVideo(UploadVideoRequest request,
                                                            long shopId, String accessToken) {
        return uploadVideo(request, ShopTarget.of(shopId, accessToken));
    }

    /** Upload a video for chat; shop resolved by shopId. */
    public ShopeeApiResponse<UploadVideoResult> uploadVideo(UploadVideoRequest request,
                                                            long shopId) {
        return uploadVideo(request, client.registry().target(shopId));
    }

    /** Upload a video for chat; shop resolved by alias. */
    public ShopeeApiResponse<UploadVideoResult> uploadVideo(UploadVideoRequest request,
                                                            String shopAlias) {
        return uploadVideo(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UploadVideoResult> uploadVideo(UploadVideoRequest request,
                                                             ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_UPLOAD_VIDEO).apiType(ApiType.SHOP)
                .method(io.github.liroxlabs.shopee.core.request.HttpMethod.POST)
                .scopeId(target.getScopeId())
                .multipart(request.toMultipart())
                .build();
        return client.execute(target, apiRequest, UploadVideoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.sellerchat.get_video_upload_result
    // ------------------------------------------------------------------

    /** Get the video upload result (explicit access token). */
    public ShopeeApiResponse<GetVideoUploadResultResult> getVideoUploadResult(
            GetVideoUploadResultRequest request, long shopId, String accessToken) {
        return getVideoUploadResult(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the video upload result; shop resolved by shopId. */
    public ShopeeApiResponse<GetVideoUploadResultResult> getVideoUploadResult(
            GetVideoUploadResultRequest request, long shopId) {
        return getVideoUploadResult(request, client.registry().target(shopId));
    }

    /** Get the video upload result; shop resolved by alias. */
    public ShopeeApiResponse<GetVideoUploadResultResult> getVideoUploadResult(
            GetVideoUploadResultRequest request, String shopAlias) {
        return getVideoUploadResult(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetVideoUploadResultResult> getVideoUploadResult(
            GetVideoUploadResultRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_VIDEO_UPLOAD_RESULT,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetVideoUploadResultResult.class);
    }

    // ------------------------------------------------------------------
    // v2.sellerchat.get_csat_msg_details
    // ------------------------------------------------------------------

    /** Get the CSAT message details (explicit access token). */
    public ShopeeApiResponse<GetCsatMsgDetailsResult> getCsatMsgDetails(
            GetCsatMsgDetailsRequest request, long shopId, String accessToken) {
        return getCsatMsgDetails(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the CSAT message details; shop resolved by shopId. */
    public ShopeeApiResponse<GetCsatMsgDetailsResult> getCsatMsgDetails(
            GetCsatMsgDetailsRequest request, long shopId) {
        return getCsatMsgDetails(request, client.registry().target(shopId));
    }

    /** Get the CSAT message details; shop resolved by alias. */
    public ShopeeApiResponse<GetCsatMsgDetailsResult> getCsatMsgDetails(
            GetCsatMsgDetailsRequest request, String shopAlias) {
        return getCsatMsgDetails(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetCsatMsgDetailsResult> getCsatMsgDetails(
            GetCsatMsgDetailsRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_CSAT_MSG_DETAILS,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetCsatMsgDetailsResult.class);
    }
}