package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.get_pause_status} and
 * {@code v2.logistics.set_pause_status}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PauseStatusResult {

    /**
     * The current pause status of the logistics channels under the shop:
     * true = all relevant channels paused, false = running.
     */
    private Boolean isPaused;

    /**
     * The time at which the paused channels resume automatically (only
     * when isPaused = true).
     */
    private Long pauseEndTime;

    /**
     * The remaining pause quota of the shop on the current day in
     * seconds (only when isPaused = false).
     */
    private Long remainingPauseQuota;
}