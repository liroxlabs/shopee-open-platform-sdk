package io.github.liroxlabs.shopee.api.video.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.video.get_video_detail_product_performance}: the
 * performance of the products linked to one posted video, filterable by
 * item id / name (paged).
 */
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

    private GetVideoDetailProductPerformanceRequest(Builder b) {
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.postId = b.postId;
        this.itemId = b.itemId;
        this.itemName = b.itemName;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long pageNo;
        private Long pageSize;
        private String postId;
        private Long itemId;
        private String itemName;

        public Builder pageNo(Long pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder postId(String postId) {
            this.postId = postId;
            return this;
        }

        public Builder itemId(Long itemId) {
            this.itemId = itemId;
            return this;
        }

        public Builder itemName(String itemName) {
            this.itemName = itemName;
            return this;
        }

        public GetVideoDetailProductPerformanceRequest build() {
            GetVideoDetailProductPerformanceRequest request =
                    new GetVideoDetailProductPerformanceRequest(this);
            request.validate();
            return request;
        }
    }
}