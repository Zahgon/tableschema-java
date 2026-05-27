package io.frictionlessdata.tableschema.util;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.json.JsonReadFeature;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.node.TextNode;
import io.frictionlessdata.tableschema.exception.JsonParsingException;
import io.frictionlessdata.tableschema.exception.JsonSerializingException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

public final class JsonUtil {

    private static JsonUtil instance;

    private ObjectMapper mapper;

    private JsonUtil() {
        this.mapper = JsonMapper.builder().enable(JsonReadFeature.ALLOW_UNESCAPED_CONTROL_CHARS).enable(JsonParser.Feature.ALLOW_SINGLE_QUOTES).enable(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS).findAndAddModules().build().setSerializationInclusion(JsonInclude.Include.NON_NULL);
        //.setDefaultSetterInfo(JsonSetter.Value.forContentNulls(Nulls.AS_EMPTY));;
    }

    public static JsonUtil getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectMapper getMapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectNode createNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TextNode createTextNode(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JsonNode createNode(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JsonNode createNode(Object content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArrayNode createArrayNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArrayNode createArrayNode(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArrayNode createArrayNode(Object content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String serialize(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String serialize(Object value, boolean indent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T deserialize(String value, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T deserialize(String value, TypeReference<T> typeRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T deserialize(JsonNode value, TypeReference<T> typeRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T deserialize(JsonNode value, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JsonNode readValue(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JsonNode readValue(InputStream value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T convertValue(Object value, TypeReference<T> ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T convertValue(Object value, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // if it uses the extended double quote character sometimes found in CSV files
    private String sanitize(String string) {
        if (string.startsWith("[“") || string.startsWith("{“")) {
            // replace both left and right versions
            return string.replace("“", "\"").replace("”", "\"");
        } else
            return string;
    }

    private ObjectWriter _getWriter(boolean indent) {
        return (indent) ? mapper.writer(new DefaultPrettyPrinter()) : mapper.writer(new MinimalPrettyPrinter());
    }
}
