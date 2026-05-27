package io.frictionlessdata.tableschema.io;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

public class URLFileReference implements FileReference<URL> {

    URL inputFile;

    InputStream is;

    public URLFileReference(URL source) {
        inputFile = source;
    }

    @Override
    public InputStream getInputStream() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getLocator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getFileName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
