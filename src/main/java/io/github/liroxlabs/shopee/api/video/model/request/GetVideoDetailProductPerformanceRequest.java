package io.github.liroxlabs.shopee.api.video.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.video.get_video_detail_product_performance}: the
 * performance of the products linked to one posted video, filterable by
 * item id / name (paged).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoDetailProductPerformanceRequest {

    /** The start page (starting from 1). Required. */
    private Long pageNo;

    /** The number of items per page (max 20). Required. */
    private Long pageSize;

    /** The unique identifier of the posted Shopee Video. Required. */
    private String postId;

    /** Shopee's unique identifier for an item filter. Required. */
    private Long itemId;

    /** The item name filter. Required. */
    private String itemName;

    private GetVideoDetailProductPerformanceRequest(
            Long pageNo,
            Long pageSize,
            String postId,
            Long itemId,
            String itemName) {
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.postId = postId;
        this.itemId = itemId;
        this.itemName = itemName;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        m.put("post_id", postId);
        if (itemId != null) {
            m.put("item_id", String.valueOf(itemId));
        }
        if (itemName != null) {
            m.put("item_name", itemName);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (pageNo == null || pageNo < 1) {
            throw new IllegalArgumentException("pageNo is required and must start from 1: " + pageNo);
        }
        if (pageSize == null || pageSize < 1 || pageSize > 20) {
            throw new IllegalArgumentException("pageSize must be 1-20: " + pageSize);
        }
        if (postId == null || postId.isEmpty()) {
            throw new IllegalArgumentException("postId is required");
        }
        if (itemId == null) {
            throw new IllegalArgumentException("itemId is required");
        }
        if (itemName == null || itemName.isEmpty()) {
            throw new IllegalArgumentException("itemName is required");
        }
    }
}