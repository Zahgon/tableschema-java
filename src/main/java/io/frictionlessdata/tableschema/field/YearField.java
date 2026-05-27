package io.frictionlessdata.tableschema.field;

import io.frictionlessdata.tableschema.exception.ConstraintsException;
import io.frictionlessdata.tableschema.exception.InvalidCastException;
import io.frictionlessdata.tableschema.exception.TypeInferringException;
import java.net.URI;
import java.time.Year;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class YearField extends Field<Year> {

    // yyyy
    private static final String REGEX_YEAR = "([0-9]{4})";

    YearField() {
        super();
    }

    public YearField(String name) {
        super(name, FIELD_TYPE_YEAR);
    }

    public YearField(String name, String format, String title, String description, URI rdfType, Map<String, Object> constraints, Map<String, Object> options, String example) {
        super(name, FIELD_TYPE_YEAR, format, title, description, rdfType, constraints, options, example);
    }

    @Override
    public Year parseValue(String value, String format, Map<String, Object> options) throws TypeInferringException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object formatValueForJson(Year value) throws InvalidCastException, ConstraintsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String formatValueAsString(Year value, String format, Map<String, Object> options) throws InvalidCastException, ConstraintsException {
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
    Year checkMinimumConstraintViolated(Year value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
