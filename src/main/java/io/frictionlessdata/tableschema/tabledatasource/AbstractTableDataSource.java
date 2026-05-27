package io.frictionlessdata.tableschema.tabledatasource;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 */
public abstract class AbstractTableDataSource<T> implements TableDataSource {

    String[] headers;

    T dataSource = null;

    File workDir;

    AbstractTableDataSource() {
    }

    AbstractTableDataSource(T dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<String[]> getDataAsStringArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getFileContents(String path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
