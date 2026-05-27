package io.frictionlessdata.tableschema.iterator;

import io.frictionlessdata.tableschema.Table;

public class SimpleTableIterator extends TableIterator<String[]> {

    public SimpleTableIterator(Table table) {
        super(table);
    }

    public SimpleTableIterator(Table table, boolean relations) {
        this(table);
        this.relations = relations;
    }

    @Override
    public String[] next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
