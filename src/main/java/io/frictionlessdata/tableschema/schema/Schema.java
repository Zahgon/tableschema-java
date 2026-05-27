package io.frictionlessdata.tableschema.schema;

import com.fasterxml.jackson.annotation.*;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.networknt.schema.ValidationMessage;
import io.frictionlessdata.tableschema.Table;
import io.frictionlessdata.tableschema.exception.PrimaryKeyException;
import io.frictionlessdata.tableschema.exception.TableSchemaException;
import io.frictionlessdata.tableschema.exception.TypeInferringException;
import io.frictionlessdata.tableschema.exception.ValidationException;
import io.frictionlessdata.tableschema.field.Field;
import io.frictionlessdata.tableschema.fk.ForeignKey;
import io.frictionlessdata.tableschema.io.FileReference;
import io.frictionlessdata.tableschema.io.LocalFileReference;
import io.frictionlessdata.tableschema.io.URLFileReference;
import io.frictionlessdata.tableschema.util.JsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.*;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.*;
import java.util.stream.Collectors;

/**
 * This class implements the Table Schema specification from https://specs.frictionlessdata.io//table-schema/index.html
 *
 * Table Schema is a simple language- and implementation-agnostic way to declare a schema for tabular data.
 * Table Schema is well suited for use cases around handling and validating tabular data in text formats such as CSV,
 * but its utility extends well beyond this core usage, towards a range of applications where data benefits
 * from a portable schema format
 *
 * This class is the Java implementation of a Table Schema. It makes a semantic difference between:
 * <ul>
 *      <li>constructing a Schema from scratch (e.g. empty or from a Collection of Fields)</li>
 *      <li>the various overloaded `fromSource()` methods that read a Schema from a URL or File or InputStream.</li>
 *      <li>guessing a Schema from a sample of data ("inferring" a Schema), the `infer()` methods</li>
 * </ul>
 *
 * Schemas can be serialized to File or OutputStream via the `writeJson()` Methods. The seriolized form
 * can be used to re-create a schema via the `fromSource()` method.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(value = Include.NON_EMPTY)
@JsonPropertyOrder({ "fields", "missingValues", "primaryKey", "foreignKeys" })
public class Schema implements SchemaInterface {

    private static final Logger log = LoggerFactory.getLogger(Schema.class);

    public static final String JSON_KEY_FIELDS = "fields";

    public static final String JSON_KEY_MISSING_VALUES = "missingValues";

    public static final String JSON_KEY_PRIMARY_KEY = "primaryKey";

    public static final String JSON_KEY_FOREIGN_KEYS = "foreignKeys";

    /**
     * The charset or encoding of the schema
     */
    @JsonIgnore
    private Charset charset = StandardCharsets.UTF_8;

    // the schema validator
    @JsonIgnore
    private FormalSchemaValidator tableFormalSchemaValidator = null;

    /**
     * List of {@link Field}s of this schema
     */
    @JsonProperty(JSON_KEY_FIELDS)
    List<Field<?>> fields = new ArrayList<>();

    /**
     * List of mssing value definitions of this schema
     */
    @JsonProperty(JSON_KEY_MISSING_VALUES)
    List<String> missingValues = new ArrayList<>();

    /**
     * The primary key of this schema, if any
     */
    @JsonProperty(JSON_KEY_PRIMARY_KEY)
    private Object primaryKey = null;

    /**
     * List of {@link ForeignKey}s of this schema
     */
    @JsonProperty(JSON_KEY_FOREIGN_KEYS)
    private final List<ForeignKey> foreignKeys = new ArrayList<>();

    /**
     * Whether validation errors should be thrown as exceptions or only reported
     */
    @JsonIgnore
    boolean strictValidation = true;

    @JsonIgnore
    private final List<ValidationException> errors = new ArrayList<>();

    @JsonIgnore
    FileReference<?> reference;

    /**
     * Create an empty table schema without strict validation
     */
    public Schema() {
        this.initValidator();
    }

    /**
     * Create an empty table schema
     *
     * @param strict whether to enforce strict validation
     */
    public Schema(boolean strict) {
        this.strictValidation = strict;
        this.initValidator();
    }

    /**
     * Create and validate a new table schema using a collection of fields.
     *
     * @param fields the fields to use for the Table
     * @param strict whether to enforce strict validation
     * @throws ValidationException thrown if parsing throws an exception
     */
    public Schema(Collection<Field<?>> fields, boolean strict) throws ValidationException {
        this.strictValidation = strict;
        this.fields = new ArrayList<>(fields);
        initValidator();
        validate();
    }

    /**
     * Read, create, and validate a table schema from an {@link java.io.InputStream}.
     *
     * @param inStream the InputStream to read the schema JSON data from
     * @param strict   whether to enforce strict validation
     * @throws IOException thrown if reading from the stream or parsing throws an exception
     */
    public static Schema fromJson(InputStream inStream, boolean strict) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Read, create, and validate a table schema from a remote location.
     *
     * @param schemaUrl the URL to read the schema JSON data from
     * @param strict    whether to enforce strict validation
     * @throws IOException thrown if reading from the stream or parsing throws an exception
     */
    public static Schema fromJson(URL schemaUrl, boolean strict) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Read, create, and validate a table schema from a FileReference.
     *
     * @param reference the File or URL to read schema JSON data from
     * @param strict    whether to enforce strict validation
     * @throws IOException thrown if reading from the stream or parsing throws an exception
     */
    public static Schema fromJson(FileReference<?> reference, boolean strict) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Read, create, and validate a table schema from a local {@link java.io.File}.
     *
     * @param schemaFile the File to read schema JSON data from
     * @param strict     whether to enforce strict validation
     * @throws IOException thrown if reading from the stream or parsing throws an exception
     */
    public static Schema fromJson(File schemaFile, boolean strict) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Read, create, and validate a table schema from a JSON string.
     *
     * @param schemaJson the File to read schema JSON data from
     * @param strict     whether to enforce strict validation
     * @throws IOException thrown if reading from the stream or parsing throws an exception
     */
    public static Schema fromJson(String schemaJson, boolean strict) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Infer the data types and return the generated schema.
     *
     * @param data    a List of table rows
     * @param headers the table headers
     * @return Schema generated from the inferred input
     * @throws TypeInferringException if inferring of the Schema fails
     */
    public static Schema infer(List<Object[]> data, String[] headers) throws TypeInferringException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Infer the data types and return the generated schema.
     *
     * @param data     a List of table rows
     * @param headers  the table headers
     * @param rowLimit maximal number of rows to use for Schema inferral
     * @return Schema generated from the inferred input
     * @throws TypeInferringException if inferring of the Schema fails
     * @throws IOException            if an underlying IOException is thrown
     */
    public static Schema infer(List<Object[]> data, String[] headers, int rowLimit) throws TypeInferringException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Infers a table schema from various data sources.
     *
     * This method attempts to infer a schema by reading data from one or more sources
     * (direct data, files, or URLs), creating tables from each source, and then inferring
     * schemas from those tables. All inferred schemas must be equal, otherwise an exception
     * is thrown.
     * This method can incur a significant performance penalty for large data sets, in that case use the
     * overloaded method with a row limit.
     *
     * @param data    Direct data source - can be a String containing table data or an ArrayNode
     *                containing JSON representation of table data. May be null if using file or URL sources.
     * @param charset  The character encoding to use when reading from URLs. Used for URL streams only.
     *
     * @return         The inferred Schema that is consistent across all provided data sources
     * @throws IllegalStateException if no valid data source is provided, if the data type is not supported,
     *                              or if schemas inferred from different sources are not equal
     * @throws RuntimeException     if an IOException occurs while reading from files or URLs
     */
    public static Schema infer(Object data, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Infers a table schema from various data sources.
     *
     * This method attempts to infer a schema by reading data from one or more sources
     * (direct data, files, or URLs), creating tables from each source, and then inferring
     * schemas from those tables. All inferred schemas must be equal, otherwise an exception
     * is thrown.
     *
     * @param data    Direct data source - can be a String containing table data or an ArrayNode
     *                containing JSON representation of table data. May be null if using file or URL sources.
     * @param charset  The character encoding to use when reading from URLs. Used for URL streams only.
     * @param rowLimit The max numer of rows to scan. Huge input files can take a considerable time    to infer.
     * @return         The inferred Schema that is consistent across all provided data sources
     * @throws IllegalStateException if no valid data source is provided, if the data type is not supported,
     *                              or if schemas inferred from different sources are not equal
     * @throws RuntimeException     if an IOException occurs while reading from files or URLs
     */
    public static Schema infer(Object data, Charset charset, int rowLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if schema is valid or not.
     *
     * @return true if schema is valid
     */
    @Override
    @JsonIgnore
    public boolean isValid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeJson(File outputFile) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void writeJson(OutputStream output) throws IOException {
        try (BufferedWriter file = new BufferedWriter(new OutputStreamWriter(output, charset))) {
            file.write(this.asJson());
        }
    }

    @Override
    public void addField(Field<?> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add a field from a JSON string representation.
     *
     * @param json serialized JSON oject
     */
    public void addField(String json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Field<?>> getFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieve a field by its `name` property.
     *
     * @return the matching Field or null if no name matches
     */
    @Override
    public Field<?> getField(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public List<String> getFieldNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getMissingValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMissingValues(List<String> missingValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @JsonIgnore
    public String[] getHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FileReference<?> getReference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Test whether this Schema contains a field with the given `name` property.
     *
     * @return true if a field with the given names exists or false if no name matches
     */
    boolean hasField(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    boolean hasFields() {
        return !this.getFields().isEmpty();
    }

    @Override
    @JsonIgnore
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <Any> Any getPrimaryKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set primary key, either string or collection of strings
     *
     * @param key the names of the compound primary key column
     */
    @JsonProperty("primaryKey")
    public void setPrimaryKey(Object key) throws PrimaryKeyException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set single primary key
     *
     * @param key the name of the primary key column
     */
    public void setPrimaryKey(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set compound primary key
     *
     * @param keys the names of the compound primary key column
     */
    public void setPrimaryKey(String[] keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    List<String> getPrimaryKeyParts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ForeignKey> getForeignKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ValidationException> getErrors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * For consistency, use {@link #asJson()} instead
     * @return JSON-Representation
     */
    @Deprecated()
    @JsonIgnore
    public String getJson() {
        return asJson();
    }

    @JsonIgnore
    public String asJson() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addForeignKey(ForeignKey foreignKey) {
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
    public boolean similar(Schema other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Validate the loaded Schema against the Table. Check that the primary and foreign keys can be found
     * <p>
     * Validation is strict or lenient depending on how the Schema was
     * instantiated with the `strictValidation` flag. With strict validation, all validation
     * errors will lead to a ValidationException thrown.
     *
     * @throws ValidationException If validation fails and validation is strict
     */
    @JsonIgnore
    public void validate(Table t) throws ValidationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Validate the loaded Schema. First do a formal validation via JSON schema,
     * then check foreign keys match to existing fields.
     * <p>
     * Validation is strict or lenient depending on how the Schema was
     * instantiated with the `strictValidation` flag. With strict validation, all validation
     * errors will lead to a ValidationException thrown.
     *
     * @throws ValidationException If validation fails and validation is strict
     */
    @Override
    @JsonIgnore
    public void validate() throws ValidationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void initValidator() {
        // Init for validation
        InputStream tableSchemaInputStream = TypeInferrer.class.getResourceAsStream("/schemas/table-schema.json");
        this.tableFormalSchemaValidator = FormalSchemaValidator.fromJson(tableSchemaInputStream);
    }

    private void validatePrimaryKeyComponent(String foundFieldName) throws ValidationException {
        Field<?> foundField = fields.stream().filter((f) -> f.getName().equals(foundFieldName)).findFirst().orElse(null);
        if (null == foundField) {
            throw new ValidationException(String.format("Primary key field %s not found", foundFieldName));
        }
    }

    private PrimaryKeyException checkKey(String key) {
        if (!this.hasField(key)) {
            return new PrimaryKeyException("No such field: '" + key + "'.");
        }
        return null;
    }
}
