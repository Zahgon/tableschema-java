package io.frictionlessdata.tableschema.field;

import io.frictionlessdata.tableschema.exception.ConstraintsException;
import io.frictionlessdata.tableschema.exception.InvalidCastException;
import io.frictionlessdata.tableschema.exception.TypeInferringException;
import java.net.URI;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DateField extends Field<LocalDate> {

    // ISO8601 format yyyy-MM-dd
    private static final String REGEX_DATE = "([0-9]{4})-(1[0-2]|0[1-9])-(3[0-1]|0[1-9]|[1-2][0-9])";

    DateField() {
        super();
    }

    public DateField(String name) {
        super(name, FIELD_TYPE_DATE);
    }

    public DateField(String name, String format, String title, String description, URI rdfType, Map<String, Object> constraints, Map<String, Object> options, String example) {
        super(name, FIELD_TYPE_DATE, format, title, description, rdfType, constraints, options, example);
    }

    @Override
    public LocalDate parseValue(String value, String format, Map<String, Object> options) throws TypeInferringException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object formatValueForJson(LocalDate value) throws InvalidCastException, ConstraintsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String formatValueAsString(LocalDate value, String format, Map<String, Object> options) throws InvalidCastException, ConstraintsException {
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
    LocalDate checkMinimumConstraintViolated(LocalDate value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String parseDateFormat(String cString) {
        String retVal = cString;
        retVal = retVal.replaceAll("%d", "dd");
        retVal = retVal.replaceAll("%m", "MM");
        retVal = retVal.replaceAll("%y", "yy");
        retVal = retVal.replaceAll("%Y", "yyyy");
        return retVal;
    }
}
