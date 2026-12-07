package io.github.liroxlabs.shopee.api.ads.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ads.list_gms_user_deleted_item}: the item ids the
 * user deleted from the shop's GMS campaign.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ListGmsUserDeletedItemResult {

    /** The GMS campaign id. */
    private Long campaignId;

    /** List of deleted item ids. */
    private List<Long> itemIdList;

    /** Total number of deleted item ids. */
    private Long total;

    /** Indicates that there are more item ids. */
    private Boolean hasNextPage;
}