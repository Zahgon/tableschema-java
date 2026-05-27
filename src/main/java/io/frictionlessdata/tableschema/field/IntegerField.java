package io.frictionlessdata.tableschema.field;

import io.frictionlessdata.tableschema.exception.ConstraintsException;
import io.frictionlessdata.tableschema.exception.InvalidCastException;
import io.frictionlessdata.tableschema.exception.TypeInferringException;
import java.math.BigInteger;
import java.net.URI;
import java.util.Map;

/**
 * [According to spec](http://frictionlessdata.io/specs/table-schema/index.html#number), a number field
 * consists of "a non-empty finite-length sequence of decimal digits".
 */
public class IntegerField extends Field<BigInteger> {

    IntegerField() {
        super();
    }

    public IntegerField(String name) {
        super(name, FIELD_TYPE_INTEGER);
    }

    public IntegerField(String name, String format, String title, String description, URI rdfType, Map<String, Object> constraints, Map<String, Object> options, String example) {
        super(name, FIELD_TYPE_INTEGER, format, title, description, rdfType, constraints, options, example);
    }

    @Override
    public BigInteger parseValue(String value, String format, Map<String, Object> options) throws TypeInferringException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String formatValueAsString(BigInteger value, String format, Map<String, Object> options) throws InvalidCastException, ConstraintsException {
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
    BigInteger checkMinimumConstraintViolated(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    BigInteger checkMinimumContraintViolated(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
