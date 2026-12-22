package io.github.liroxlabs.shopee.api.chat.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/*
 * Shared entity of the chat module.

 * <p>Extracted from identical nested definitions: SendMessageRequest, MessageEntry.
 * The original nested classes were removed so that request and response
 * models share this single type.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SourceContentEntry {

    /** Order serial number of the quoted order message. */
    private String orderSn;

    /** Item ID of the quoted item message. */
    private Long itemId;

}
