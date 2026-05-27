package io.frictionlessdata.tableschema.iterator;

import io.frictionlessdata.tableschema.Table;
import io.frictionlessdata.tableschema.field.Field;
import io.frictionlessdata.tableschema.schema.Schema;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Iterator that can read data from a Table in the various permutations
 * of the `keyed`, `extended`, `cast`, `relations` flags.
 */
public class TableIterator<T> implements Iterator<T> {

    /**
     * The table's headers
     */
    String[] headers = null;

    /**
     * The table's Schema
     */
    Schema schema = null;

    /**
     * the underlying iterator
     */
    Iterator<String[]> wrappedIterator = null;

    /**
     * If true, return rows of Map objects, otherwise rows of Arrays
     */
    boolean keyed = false;

    /**
     * If true, return rows of entries in the extended format
     */
    boolean extended = false;

    /**
     * If true, case values to Java objects
     */
    boolean cast = true;

    /**
     * follow relations to other tables
     */
    boolean relations = false;

    /**
     * Mapping of column indices between Schema and CSV file headers
     */
    Map<Integer, Integer> mapping = null;

    /**
     * The index of the row when reading in `extended` mode
     */
    int index = 0;

    TableIterator() {
    }

    public TableIterator(Table table) {
        this(table, false, false, true, false);
    }

    public TableIterator(Table table, boolean keyed, boolean extended, boolean cast, boolean relations) {
        this.init(table);
        this.keyed = keyed;
        this.extended = extended;
        this.cast = cast;
        this.relations = relations;
    }

    void init(Table table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
