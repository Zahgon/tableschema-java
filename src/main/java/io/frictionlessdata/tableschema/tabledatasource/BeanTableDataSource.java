package io.frictionlessdata.tableschema.tabledatasource;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.google.common.collect.Iterators;
import io.frictionlessdata.tableschema.annotations.FieldFormat;
import io.frictionlessdata.tableschema.field.Field;
import io.frictionlessdata.tableschema.schema.BeanSchema;
import io.frictionlessdata.tableschema.util.JsonUtil;
import java.util.*;

/**
 * Implements a {@link TableDataSource} based on a Java Bean class.
 */
public class BeanTableDataSource<C> extends AbstractTableDataSource<C> {

    private final Class<C> type;

    private final List<C> beans;

    public BeanTableDataSource(Collection<C> data, Class<C> type) {
        beans = new ArrayList<>(data);
        this.type = type;
    }

    public BeanTableDataSource(C[] data, Class<C> type) {
        beans = Arrays.asList(data);
        this.type = type;
    }

    public BeanTableDataSource(ArrayNode json, Class<C> type) {
        beans = JsonUtil.getInstance().deserialize(json, new TypeReference<List<C>>() {
        });
        this.type = type;
    }

    public Class<C> getBeanClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasReliableHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<String[]> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Let a BeanSchema define the headers.
     */
    @Override
    public String[] getHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
