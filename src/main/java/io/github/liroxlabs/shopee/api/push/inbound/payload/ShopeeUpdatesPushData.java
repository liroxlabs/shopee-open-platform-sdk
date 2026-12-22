package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Inbound push payload for {@code shopee_updates} (mechanism code {@code 5},
 * Shopee Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/3">push-mechanism/3</a>.
 * Carries platform announcements as a list of actions.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ShopeeUpdatesPushData {

    /** Announcement actions. */
    private List<Action> actions;

    /** One announcement entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class Action {

        public Action() {
        }

        /** Announcement content text. */
        private String content;

        /** Announcement time in epoch seconds. */
        private Long updateTime;

        /** Announcement title. */
        private String title;

        /** Announcement link. */
        private String url;
    }
}