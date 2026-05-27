package io.frictionlessdata.tableschema.fk;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.frictionlessdata.tableschema.Table;
import io.frictionlessdata.tableschema.exception.ForeignKeyException;
import io.frictionlessdata.tableschema.exception.ValidationException;
import io.frictionlessdata.tableschema.util.JsonUtil;
import java.util.*;

/**
 */
public class ForeignKey {

    private static final String JSON_KEY_FIELDS = "fields";

    private static final String JSON_KEY_REFERENCE = "reference";

    @JsonProperty(JSON_KEY_FIELDS)
    private Object fields = null;

    @JsonProperty(JSON_KEY_REFERENCE)
    private Reference reference = null;

    private boolean strictValidation = true;

    private final ArrayList<ValidationException> errors = new ArrayList<>();

    public ForeignKey() {
    }

    public ForeignKey(Object fields, Reference reference, boolean strict) {
        this.fields = fields;
        this.reference = reference;
        this.strictValidation = strict;
        this.validate();
    }

    public void setFields(Object fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <Any> Any getFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public List<String> getFieldNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public Map<String, String> getFieldMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReference(Reference reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Reference getReference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void validate() throws ForeignKeyException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * validate the foreign key against the table. We only can validate self-referencing FKs, as we
     * do not have access to the tables in different resources of a  datapackages in the tableschema library.
     * @param table the table to validate against
     * @throws ForeignKeyException if the foreign key is violated
     */
    public final void validate(Table table) throws ForeignKeyException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the JSON representation of the ForeignKey.
     * @return String-serialized JSON Object containing the properties of this foreign key
     */
    @JsonIgnore
    @Deprecated
    public String getJson() {
        return asJson();
    }

    /**
     * Get the JSON representation of the ForeignKey.
     * @return String-serialized JSON Object containing the properties of this  foreign key
     */
    @JsonIgnore
    public String asJson() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public ArrayList<ValidationException> getErrors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
