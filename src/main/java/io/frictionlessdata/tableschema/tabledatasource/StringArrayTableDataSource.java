package io.frictionlessdata.tableschema.tabledatasource;

import java.util.*;

/**
 */
public class StringArrayTableDataSource extends AbstractTableDataSource<Collection<String[]>> {

    private final String[] headers;

    public StringArrayTableDataSource(Collection<String[]> data, String[] headers) {
        this.dataSource = data;
        this.headers = headers;
    }

    public StringArrayTableDataSource(String[][] data, String[] headers) {
        this.dataSource = Arrays.asList(data);
        this.headers = headers;
    }

    @Override
    public Iterator<String[]> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String[]> getDataAsStringArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] getHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasReliableHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
