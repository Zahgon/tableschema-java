package io.frictionlessdata.tableschema.field;

import com.fasterxml.jackson.annotation.*;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.databind.JsonNode;
import io.frictionlessdata.tableschema.exception.ConstraintsException;
import io.frictionlessdata.tableschema.exception.InvalidCastException;
import io.frictionlessdata.tableschema.exception.TypeInferringException;
import io.frictionlessdata.tableschema.util.JsonUtil;
import org.apache.commons.lang3.StringUtils;
import java.math.BigDecimal;
import java.net.URI;
import java.time.*;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Definition of a field in a data table. Doesn't hold values
 *
 * Spec: http://frictionlessdata.io/specs/table-schema/index.html#field-descriptors
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(value = Include.NON_EMPTY)
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, defaultImpl = AnyField.class, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "type", visible = true)
@JsonPropertyOrder({ "name", "title", "type", "format", "example", "description", "rdfType", "constraints" })
@JsonSubTypes({ @JsonSubTypes.Type(value = StringField.class, name = Field.FIELD_TYPE_STRING), @JsonSubTypes.Type(value = IntegerField.class, name = Field.FIELD_TYPE_INTEGER), @JsonSubTypes.Type(value = NumberField.class, name = Field.FIELD_TYPE_NUMBER), @JsonSubTypes.Type(value = BooleanField.class, name = Field.FIELD_TYPE_BOOLEAN), @JsonSubTypes.Type(value = ObjectField.class, name = Field.FIELD_TYPE_OBJECT), @JsonSubTypes.Type(value = ArrayField.class, name = Field.FIELD_TYPE_ARRAY), @JsonSubTypes.Type(value = DateField.class, name = Field.FIELD_TYPE_DATE), @JsonSubTypes.Type(value = TimeField.class, name = Field.FIELD_TYPE_TIME), @JsonSubTypes.Type(value = DatetimeField.class, name = Field.FIELD_TYPE_DATETIME), @JsonSubTypes.Type(value = YearField.class, name = Field.FIELD_TYPE_YEAR), @JsonSubTypes.Type(value = YearmonthField.class, name = Field.FIELD_TYPE_YEARMONTH), @JsonSubTypes.Type(value = DurationField.class, name = Field.FIELD_TYPE_DURATION), @JsonSubTypes.Type(value = GeopointField.class, name = Field.FIELD_TYPE_GEOPOINT), @JsonSubTypes.Type(value = GeojsonField.class, name = Field.FIELD_TYPE_GEOJSON), @JsonSubTypes.Type(value = AnyField.class, name = Field.FIELD_TYPE_ANY) })
public abstract class Field<T> {

    public static final String FIELD_TYPE_STRING = "string";

    public static final String FIELD_TYPE_INTEGER = "integer";

    public static final String FIELD_TYPE_NUMBER = "number";

    public static final String FIELD_TYPE_BOOLEAN = "boolean";

    public static final String FIELD_TYPE_OBJECT = "object";

    public static final String FIELD_TYPE_ARRAY = "array";

    public static final String FIELD_TYPE_DATE = "date";

    public static final String FIELD_TYPE_TIME = "time";

    public static final String FIELD_TYPE_DATETIME = "datetime";

    public static final String FIELD_TYPE_YEAR = "year";

    public static final String FIELD_TYPE_YEARMONTH = "yearmonth";

    public static final String FIELD_TYPE_DURATION = "duration";

    public static final String FIELD_TYPE_GEOPOINT = "geopoint";

    public static final String FIELD_TYPE_GEOJSON = "geojson";

    public static final String FIELD_TYPE_ANY = "any";

    private static final List<String> wellKnownFieldTypes = Arrays.asList(FIELD_TYPE_STRING, FIELD_TYPE_INTEGER, FIELD_TYPE_NUMBER, FIELD_TYPE_BOOLEAN, FIELD_TYPE_OBJECT, FIELD_TYPE_ARRAY, FIELD_TYPE_DATE, FIELD_TYPE_TIME, FIELD_TYPE_DATETIME, FIELD_TYPE_YEAR, FIELD_TYPE_YEARMONTH, FIELD_TYPE_DURATION, FIELD_TYPE_GEOPOINT, FIELD_TYPE_GEOJSON, FIELD_TYPE_ANY);

    public static final String FIELD_FORMAT_DEFAULT = "default";

    public static final String FIELD_FORMAT_ARRAY = "array";

    public static final String FIELD_FORMAT_OBJECT = "object";

    public static final String FIELD_FORMAT_TOPOJSON = "topojson";

    public static final String FIELD_FORMAT_URI = "uri";

    public static final String FIELD_FORMAT_EMAIL = "email";

    public static final String FIELD_FORMAT_BINARY = "binary";

    public static final String FIELD_FORMAT_UUID = "uuid";

    public static final String FIELD_FORMAT_ANY = "any";

    public static final String CONSTRAINT_KEY_REQUIRED = "required";

    public static final String CONSTRAINT_KEY_UNIQUE = "unique";

    public static final String CONSTRAINT_KEY_MIN_LENGTH = "minLength";

    public static final String CONSTRAINT_KEY_MAX_LENGTH = "maxLength";

    public static final String CONSTRAINT_KEY_MINIMUM = "minimum";

    public static final String CONSTRAINT_KEY_MAXIMUM = "maximum";

    public static final String CONSTRAINT_KEY_PATTERN = "pattern";

    public static final String CONSTRAINT_KEY_ENUM = "enum";

    public static final String JSON_KEY_NAME = "name";

    public static final String JSON_KEY_TYPE = "type";

    public static final String JSON_KEY_FORMAT = "format";

    public static final String JSON_KEY_TITLE = "title";

    public static final String JSON_KEY_RDFTYPE = "rdfType";

    public static final String JSON_KEY_DESCRIPTION = "description";

    public static final String JSON_KEY_CONSTRAINTS = "constraints";

    /**
     * The field descriptor MUST contain a `name` property.
     * `name` SHOULD NOT be considered case sensitive in determining uniqueness.
     * However, since it should correspond to the name of the field in the data file it
     * may be important to preserve case.
     * http://frictionlessdata.io/specs/table-schema/index.html#field-descriptors
     */
    private String name = "";

    /**
     * A human readable label or title for the field
     */
    private String title = null;

    /**
     * A description for this field e.g. "The recipient of the funds"
     */
    private String description = null;

    /**
     * An example value for the field"
     */
    private String example = null;

    /**
     * A field's `type` property is a string indicating the type of this field.
     * http://frictionlessdata.io/specs/table-schema/index.html#field-descriptors
     */
    String type = "";

    /**
     * A field's `format` property is a string, indicating a format for the field type.
     * http://frictionlessdata.io/specs/table-schema/index.html#field-descriptors
     */
    String format = FIELD_FORMAT_DEFAULT;

    /**
     * A richer, "semantic", description of the "type" of data in a given column MAY be
     * provided using a rdfType property on a field descriptor.
     *
     * The value of of the rdfType property MUST be the URI of a RDF Class, that is an
     * instance or subclass of RDF Schema Class object
     * http://frictionlessdata.io/specs/table-schema/index.html#rich-types
     */
    private URI rdfType = null;

    Map<String, Object> constraints = null;

    @JsonIgnore
    Map<String, Object> options = new HashMap<>();

    @JsonAnyGetter
    public Map<String, Object> otherFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonAnySetter
    public void setOtherField(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constructor for our reflection-based instantiation only
     */
    Field() {
    }

    Field(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public Field(String name, String type, String format, String title, String description, URI rdfType, Map<String, Object> constraints, Map<String, Object> options, String example) {
        this.name = name;
        this.type = type;
        this.format = format;
        this.title = title;
        this.rdfType = rdfType;
        this.description = description;
        this.constraints = constraints;
        this.options = options;
        this.example = example;
    }

    public static Field<?> fromJson(String json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCompatibleValue(String value, String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse string value into Java object according to the Field type. If `value` can't be
     * parsed, throw a TypeInferringException
     * @param value String serialization of Field value
     * @param format applicable format
     * @param options applicable options
     * @return Deserialized object
     * @throws TypeInferringException if parsing fails because value can't be parsed
     */
    public abstract T parseValue(String value, String format, Map<String, Object> options) throws TypeInferringException;

    abstract String formatValueAsString(T value, String format, Map<String, Object> options) throws InvalidCastException, ConstraintsException;

    public String formatValueAsString(T value) throws InvalidCastException, ConstraintsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract String formatObjectValueAsString(Object value, String format, Map<String, Object> options) throws InvalidCastException, ConstraintsException;

    public Object formatValueForJson(T value) throws InvalidCastException, ConstraintsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Given a value, try to parse the format. Some Field types don't have variant
     * formats and will always return `default`
     *
     * @param value sample value encoded as string
     * @param options format options
     * @return inferred format encoded as a string
     */
    public abstract String parseFormat(String value, Map<String, Object> options);

    /**
     * Use the Field definition to cast a value into the Field type.
     * Enforces constraints by default.
     * @param value the value string to cast
     * @return result of the cast operation
     * @throws InvalidCastException if the content of `value` cannot be cast to the destination type
     * @throws ConstraintsException thrown if `enforceConstraints` was set to `true`and constraints were violated
     */
    public T castValue(String value) throws InvalidCastException, ConstraintsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract T checkMinimumConstraintViolated(T value);

    /**
     * Returns a Map with all the constraints that have been violated.
     * @param value either a JSONArray/JSONObject or a string containing JSON
     * @return Map containing all the contraints violations
     */
    public Map<String, Object> checkConstraintViolations(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Field<?> forType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the JSON representation of the Field.
     * @return String-serialized JSON Object containing the properties of this field
     */
    @JsonIgnore
    @Deprecated
    public String getJson() {
        return asJson();
    }

    /**
     * Get the JSON representation of the Field.
     * @return String-serialized JSON Object containing the properties of this field
     */
    @JsonIgnore
    public String asJson() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public String getCastMethodName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFormat(String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTitle(String title) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getConstraints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConstraints(Map<String, Object> constraints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public URI getRdfType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRdfType(URI rdfType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExample() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExample(String example) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOptions(Map<String, Object> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Similar to {@link #equals(Object)}, but disregards the `format` property
     * to allow for Schemas that are similar except that Fields have no
     * defined format. Also treats null and empty string the same for `name` and
     * `type`.
     *
     * @param other the Field to compare against
     * @return true if the other Field is equals ignoring the format, false otherwise
     */
    public boolean similar(Field<?> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Use the Field definition to cast (=parse) a value into the Field type. Constraints enforcing
     * can be switched on or off.
     * @param value the value string to cast
     * @param enforceConstraints whether to enforce Field constraints
     * @param options casting options
     * @return result of the cast operation
     * @throws InvalidCastException if the content of `value` cannot be cast to the destination type
     * @throws ConstraintsException thrown if `enforceConstraints` was set to `true`and constraints were violated
     */
    T castValue(String value, boolean enforceConstraints, Map<String, Object> options) throws InvalidCastException, ConstraintsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isWellKnownType(String typeName) {
        return wellKnownFieldTypes.contains(typeName);
    }

    /**
     * Disregards optional properties like `title`. Regards two fields as equal if they are
     * either the same or of the same type, have the same name and the same format and
     * constraints.
     *
     * @param o Another Field to check for equality
     * @return true if both Fields are equal
     */
    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
