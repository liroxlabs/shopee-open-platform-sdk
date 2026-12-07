package io.github.liroxlabs.shopee.core.json;

import java.io.IOException;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import io.github.liroxlabs.shopee.core.ShopeeApiException;

/**
 * Jackson wrapper tuned for the Shopee Open Platform:
 * <ul>
 *   <li>snake_case mapping for both serialization and deserialization</li>
 *   <li>unknown fields ignored (forward compatible with new API fields)</li>
 *   <li>null fields are never serialized (optional parameters are omitted)</li>
 *   <li>a scalar JSON value is accepted for list-typed fields
 *       (Shopee is inconsistent between markets: e.g. {@code product_location_id}
 *       arrives as a string in some regions and an array in others)</li>
 * </ul>
 */
public final class JsonMapper {

    private final ObjectMapper mapper;

    public JsonMapper() {
        this.mapper = new ObjectMapper();
        this.mapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
        this.mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        this.mapper.configure(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY, true);
        this.mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
    }

    public ObjectMapper objectMapper() {
        return mapper;
    }

    public String writeValueAsString(Object value) {
        try {
            return mapper.writeValueAsString(value);
        } catch (IOException e) {
            throw new ShopeeApiException("json_serialize_error",
                    "Failed to serialize request payload: " + e.getMessage(), e);
        }
    }

    public byte[] writeAsBytes(Object value) {
        try {
            return mapper.writeValueAsBytes(value);
        } catch (IOException e) {
            throw new ShopeeApiException("json_serialize_error",
                    "Failed to serialize request payload: " + e.getMessage(), e);
        }
    }

    public <T> T readValue(String json, Class<T> clazz) {
        try {
            return mapper.readValue(json, clazz);
        } catch (IOException e) {
            throw new ShopeeApiException("json_parse_error",
                    "Failed to parse response: " + e.getMessage(), e);
        }
    }

    public <T> T convertValue(Object fromValue, Class<T> clazz) {
        try {
            return mapper.convertValue(fromValue, clazz);
        } catch (IllegalArgumentException e) {
            throw new ShopeeApiException("json_parse_error",
                    "Failed to convert response: " + e.getMessage(), e);
        }
    }

    /** Convert for generic targets such as {@code List<Entry>}. */
    public <T> T convertValue(Object fromValue,
                              com.fasterxml.jackson.core.type.TypeReference<T> type) {
        try {
            return mapper.convertValue(fromValue, type);
        } catch (IllegalArgumentException e) {
            throw new ShopeeApiException("json_parse_error",
                    "Failed to convert response: " + e.getMessage(), e);
        }
    }

    /** Parses JSON into a tree, or returns null when the input is not valid JSON. */
    public JsonNode readTree(String json) {
        try {
            return mapper.readTree(json);
        } catch (IOException e) {
            return null;
        }
    }
}