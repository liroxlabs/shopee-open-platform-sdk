package io.github.liroxlabs.shopee.api.video.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.video.get_video_list}: the list of uploaded videos
 * in draft or posted status (paged).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoListRequest {

    /** List type: draft videos. */
    public static final int LIST_TYPE_DRAFT = 1;

    /** List type: videos posted to Shopee Video. */
    public static final int LIST_TYPE_POST = 2;

    /** The start page (starting from 1). Required. */
    private Integer pageNo;

    /** The number of videos per page (max 20). Required. */
    private Integer pageSize;

    /** The list type (1 = draft, 2 = post). Required. */
    private Integer listType;

    private GetVideoListRequest(Builder b) {
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.listType = b.listType;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        m.put("list_type", String.valueOf(listType));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        VideoValidate.pagination(pageNo, pageSize);
        if (listType == null || (listType != LIST_TYPE_DRAFT
                && listType != LIST_TYPE_POST)) {
            throw new IllegalArgumentException("listType must be 1 (draft) or 2 (post): "
                    + listType);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer pageNo;
        private Integer pageSize;
        private Integer listType;

        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder listType(Integer listType) {
            this.listType = listType;
            return this;
        }

        public GetVideoListRequest build() {
            GetVideoListRequest request = new GetVideoListRequest(this);
            request.validate();
            return request;
        }
    }
}