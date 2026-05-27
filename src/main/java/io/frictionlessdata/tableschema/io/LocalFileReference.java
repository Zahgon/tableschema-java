package io.frictionlessdata.tableschema.io;

import java.io.*;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class LocalFileReference implements FileReference<File> {

    private final File basePath;

    private final File inputFile;

    private final String relativePath;

    private boolean isInArchive;

    private FileInputStream is;

    public LocalFileReference(File inputFile) {
        this.basePath = inputFile.getParentFile();
        this.relativePath = inputFile.getName();
        this.inputFile = inputFile;
    }

    public LocalFileReference(File basePath, String relativePath) {
        this.basePath = basePath;
        this.relativePath = relativePath;
        inputFile = new File(basePath, relativePath);
        if (basePath.getName().toLowerCase().endsWith(".zip")) {
            isInArchive = true;
        }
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

    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Take a ZipFile and look for the `filename` entry. If it is not on the top-level,
     * look for directories and go into them (but only one level deep) and look again
     * for the `filename` entry
     * @param zipFile the ZipFile to use for looking for the `filename` entry
     * @param fileName name of the entry we are looking for
     * @return ZipEntry if found, null otherwise
     */
    private static ZipEntry findZipEntry(ZipFile zipFile, String fileName) {
        ZipEntry entry = zipFile.getEntry(fileName);
        if (null != entry)
            return entry;
        else {
            Enumeration<? extends ZipEntry> entries = zipFile.entries();
            while (entries.hasMoreElements()) {
                ZipEntry zipEntry = entries.nextElement();
                if (zipEntry.isDirectory()) {
                    entry = zipFile.getEntry(zipEntry.getName() + fileName);
                    if (null != entry)
                        return entry;
                }
            }
        }
        return null;
    }
}
