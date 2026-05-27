package io.frictionlessdata.tableschema.field;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.frictionlessdata.tableschema.exception.ConstraintsException;
import io.frictionlessdata.tableschema.exception.InvalidCastException;
import io.frictionlessdata.tableschema.exception.TypeInferringException;
import java.net.URI;
import java.util.*;

public class BooleanField extends Field<Boolean> {

    @JsonIgnore
    private static final List<String> defaultTrueValues = Arrays.asList("true", "True", "TRUE", "1");

    @JsonIgnore
    private static final List<String> defaultFalseValues = Arrays.asList("false", "False", "FALSE", "0");

    private List<String> trueValues = null;

    private List<String> falseValues = null;

    BooleanField() {
        super();
    }

    public BooleanField(String name) {
        super(name, FIELD_TYPE_BOOLEAN);
    }

    public BooleanField(String name, String format, String title, String description, URI rdfType, Map<String, Object> constraints, Map<String, Object> options, String example) {
        super(name, FIELD_TYPE_BOOLEAN, format, title, description, rdfType, constraints, options, example);
    }

    public void setTrueValues(List<String> newValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFalseValues(List<String> newValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean parseValue(String value, String format, Map<String, Object> options) throws TypeInferringException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String formatValueAsString(Boolean value) throws InvalidCastException, ConstraintsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String formatValueAsString(Boolean value, String format, Map<String, Object> options) throws InvalidCastException, ConstraintsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    String formatObjectValueAsString(Object value, String format, Map<String, Object> options) throws InvalidCastException, ConstraintsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String parseFormat(String value, Map<String, Object> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    Boolean checkMinimumConstraintViolated(Boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Field fromJson(String json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getTrueValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getFalseValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    private List<String> _getActualTrueValues() {
        if ((null == trueValues) || (trueValues.isEmpty()))
            return defaultTrueValues;
        return trueValues;
    }

    @JsonIgnore
    private List<String> _getActualFalseValues() {
        if ((null == falseValues) || (falseValues.isEmpty()))
            return defaultFalseValues;
        return falseValues;
    }
}
