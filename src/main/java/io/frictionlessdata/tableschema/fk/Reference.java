package io.frictionlessdata.tableschema.fk;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.frictionlessdata.tableschema.exception.ForeignKeyException;
import io.frictionlessdata.tableschema.exception.ValidationException;
import io.frictionlessdata.tableschema.util.JsonUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * This implements a reference from one Table to another. Weirdly, this is in tableschema as per
 * the spec: https://specs.frictionlessdata.io/table-schema/#foreign-keys while it is used from
 * the datapackage standard (Tables have no notion of resources).
 */
public class Reference {

    private static final String JSON_KEY_RESOURCE = "resource";

    private static final String JSON_KEY_FIELDS = "fields";

    @JsonProperty(JSON_KEY_RESOURCE)
    private String resourceName = null;

    @JsonProperty(JSON_KEY_FIELDS)
    private Object fields = null;

    @JsonIgnore
    private boolean strictValidation = true;

    @JsonIgnore
    private final ArrayList<ValidationException> errors = new ArrayList<>();

    public Reference() {
    }

    public Reference(String resource, Object fields, boolean strict) {
        this.resourceName = resource;
        this.fields = fields;
        this.strictValidation = strict;
        this.validate();
    }

    @JsonIgnore
    public String getResource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public void setResource(String resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public <Any> Any getFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public void setFields(Object fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public boolean isStrictValidation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public void setStrictValidation(boolean strictValidation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public List<String> getFieldNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void validate() throws ForeignKeyException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the JSON representation of the Reference.
     * @return String-serialized JSON Object containing the properties of this foreign key reference
     */
    @JsonIgnore
    @Deprecated
    public String getJson() {
        return asJson();
    }

    /**
     * Get the JSON representation of the Reference.
     * @return String-serialized JSON Object containing the properties of this  foreign key reference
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
