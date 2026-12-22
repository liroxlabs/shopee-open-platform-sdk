package io.github.liroxlabs.shopee.api.followprize.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.follow_prize.add_follow_prize}: the id of the
 * created follow prize.
 *
 * <p>NOTE: the gateway actually returns the key {@code campagin_id}
 * (sic - typo in the official API), so the field is mapped explicitly.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddFollowPrizeResult {

    /** The unique identifier of the created follow prize (doc key: campagin_id). */
    @JsonProperty("campagin_id")
    private Integer campaginId;

    public AddFollowPrizeResult(Integer campaginId) {
        this.campaginId = campaginId;
    }
}