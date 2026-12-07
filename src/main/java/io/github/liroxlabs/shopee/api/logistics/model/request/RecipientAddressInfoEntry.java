package io.github.liroxlabs.shopee.api.logistics.model.request;

import java.util.Arrays;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One {@code recipient_address_info[]} entry shared by
 * {@code v2.logistics.get_shipping_document_data_info} and
 * {@code v2.logistics.get_booking_shipping_document_data_info}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class RecipientAddressInfoEntry {

    private static final List<String> ADDRESS_KEYS =
            Arrays.asList("name", "phone", "full_address", "town", "district",
                    "city", "state");

    /**
     * The recipient address field to query: name, phone, full_address,
     * town, district, city, state, ...
     */
    private String key;

    /** The image style. */
    private AddressStyleEntry style;

    /** The image style of one queried address field. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AddressStyleEntry {

        /** Text style: bold and/or italic. */
        private List<String> textStyle;

        /** Font size, 1-108. */
        private Integer fontSize;

        /** Color string like {@code #AbCd12}. */
        private String textColor;

        /** Image width in centimeters, 0.1-30. */
        private Double imageWidth;

        /**
         * Text horizontal alignment: left, center, right.
         * Explicit {@code h_align}: Jackson would mangle the getter-derived
         * name to {@code halign}, which is not the wire field.
         */
        @JsonProperty("h_align")
        private String hAlign;

        /**
         * @throws IllegalArgumentException when a value is out of range
         */
        public void validate() {
            if (fontSize == null || fontSize < 1 || fontSize > 108) {
                throw new IllegalArgumentException("style.fontSize must be 1-108");
            }
            if (imageWidth == null || imageWidth < 0.1 || imageWidth > 30) {
                throw new IllegalArgumentException("style.imageWidth must be 0.1-30");
            }
        }
    }

    /**
     * @throws IllegalArgumentException when the key/style are invalid
     */
    public void validate() {
        if (key == null || key.isEmpty() || !ADDRESS_KEYS.contains(key)) {
            throw new IllegalArgumentException(
                    "key must be one of name/phone/full_address/town/district/city/state");
        }
        if (style == null) {
            throw new IllegalArgumentException("style is required");
        }
        style.validate();
    }
}