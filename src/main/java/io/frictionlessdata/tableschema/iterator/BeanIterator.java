package io.frictionlessdata.tableschema.iterator;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.google.common.util.concurrent.AtomicDouble;
import io.frictionlessdata.tableschema.Table;
import io.frictionlessdata.tableschema.annotations.FieldFormat;
import io.frictionlessdata.tableschema.exception.TableSchemaException;
import io.frictionlessdata.tableschema.field.ArrayField;
import io.frictionlessdata.tableschema.field.Field;
import io.frictionlessdata.tableschema.field.ObjectField;
import io.frictionlessdata.tableschema.field.StringField;
import io.frictionlessdata.tableschema.schema.BeanSchema;
import io.frictionlessdata.tableschema.util.JsonUtil;
import org.locationtech.jts.geom.Coordinate;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/**
 * {@link TableIterator} based on a Java Bean class instead of a {@link io.frictionlessdata.tableschema.schema.Schema}.
 * It therefore disregards the Schema set on the {@link io.frictionlessdata.tableschema.Table} the iterator works
 * on but creates its own Schema from the supplied `beanType`.
 *
 * @param <T> the Bean class this BeanIterator expects
 */
public class BeanIterator<T> extends TableIterator<T> {

    private final Class<T> type;

    public BeanIterator(Table table, Class<T> beanType, boolean relations) {
        this.type = beanType;
        this.relations = relations;
        init(table);
    }

    /**
     * Overrides {@link TableIterator#init(Table)} and instead of copying the Schema from the Table,
     * infers a Schema from the Bean type.
     * @param table The Table to iterate data on
     */
    @Override
    void init(Table table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void setNumberField(T obj, AnnotatedField field, Number val) {
        Class<?> fClass = field.getRawType();
        if (fClass.equals(BigDecimal.class)) {
            BigDecimal big = new BigDecimal(val.toString());
            field.setValue(obj, big);
        } else if (fClass.equals(Float.class)) {
            field.setValue(obj, (val.floatValue()));
        } else if (fClass.equals(Double.class)) {
            field.setValue(obj, (val.doubleValue()));
        } else if (fClass.equals(Integer.class)) {
            field.setValue(obj, (val.intValue()));
        } else if (fClass.equals(Long.class)) {
            field.setValue(obj, (val.longValue()));
        } else if (fClass.equals(Short.class)) {
            field.setValue(obj, (val.shortValue()));
        } else if (fClass.equals(Byte.class)) {
            field.setValue(obj, (val.byteValue()));
        } else if (fClass.equals(BigInteger.class)) {
            BigInteger big = new BigInteger(val.toString());
            field.setValue(obj, big);
        } else if (fClass.equals(AtomicInteger.class)) {
            AtomicInteger ai = new AtomicInteger();
            ai.set(val.intValue());
            field.setValue(obj, ai);
        } else if (fClass.equals(AtomicLong.class)) {
            AtomicLong ai = new AtomicLong();
            ai.set(val.longValue());
            field.setValue(obj, ai);
        } else if (fClass.equals(AtomicDouble.class)) {
            AtomicDouble ai = new AtomicDouble();
            ai.set(val.doubleValue());
            field.setValue(obj, ai);
        }
    }
}
