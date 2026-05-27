package io.frictionlessdata.tableschema.field;

import com.fasterxml.jackson.databind.JsonNode;
import com.google.common.util.concurrent.AtomicDouble;
import org.locationtech.jts.geom.Coordinate;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collection;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class FieldInferrer {

    public static Field<?> infer(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Field<?> generateStringField(Class<?> declaredClass, String name) {
        Field<?> f = null;
        if (UUID.class.equals(declaredClass)) {
            f = new StringField(name);
            f.setFormat("uuid");
        } else if (byte[].class.equals(declaredClass)) {
            f = new StringField(name);
            f.setFormat("binary");
        } else if (String.class.equals(declaredClass)) {
            f = new StringField(name);
        }
        return f;
    }

    private static Field<?> generateNumberField(Class<?> declaredClass, String name) {
        Field<?> field = null;
        if ((declaredClass.equals(Integer.class)) || (declaredClass.equals(int.class)) || (declaredClass.equals(Long.class)) || (declaredClass.equals(long.class)) || (declaredClass.equals(Short.class)) || (declaredClass.equals(short.class)) || (declaredClass.equals(Byte.class)) || (declaredClass.equals(byte.class)) || (declaredClass.equals(BigInteger.class)) || (declaredClass.equals(AtomicInteger.class)) || (declaredClass.equals(AtomicLong.class))) {
            field = new IntegerField(name);
        } else {
            if ((declaredClass.equals(Float.class)) || (declaredClass.equals(float.class)) || (declaredClass.equals(Double.class)) || (declaredClass.equals(double.class)) || (declaredClass.equals(BigDecimal.class)) || (declaredClass.equals(AtomicDouble.class))) {
                field = new NumberField(name);
            }
        }
        return field;
    }
}
