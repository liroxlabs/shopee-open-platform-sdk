package io.github.liroxlabs.shopee.api.returns.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One warehouse handling action shared by
 * {@code v2.returns.get_return_list} and
 * {@code v2.returns.get_return_detail}. Only for
 * {@code validation_type = warehouse_validation}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ReturnFollowUpActionEntry {

    /** Unique identifier of the item. */
    private Long itemId;

    /** Unique identifier of the model under the item. */
    private Long modelId;

    /** Quantity of items/models under the same current status. */
    private Integer qty;

    /** Current status within the warehouse (1: Dispose, 2: Resell, 3: ...). */
    private Integer currentStatus;

    /**
     * List of order_sn generated from the Resell process (returned only
     * when current_status = 4, Resell Outbound).
     */
    private List<String> relatedOrderSnList;

    /** Next step after a Resell failure (returned only when current_status = 5). */
    private String resellFailedNextStep;
}