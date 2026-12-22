package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Inbound push payload for {@code return_updates_push}
 * (mechanism code {@code 29}, Return Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/32">push-mechanism/32</a>.
 * Reports changed fields of a return / reverse-logistics flow with old/new
 * values. The doc sample is truncated in the source documentation; fields
 * follow the Push Parameters table (test fixtures are synthetic).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ReturnUpdatesPushData {

    /** Order number. */
    private String orderSn;

    /** Return number. */
    private String returnSn;

    /** Changed fields with old/new values. */
    private List<UpdatedValue> updatedValues;

    /** One changed field. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class UpdatedValue {

        public UpdatedValue() {
        }

        /** Field name, e.g. "return_status". */
        private String updateField;

        /** Previous value. */
        private String oldValue;

        /** New value. */
        private String newValue;

        /** Change time in epoch seconds. */
        private Long updateTime;
    }
}