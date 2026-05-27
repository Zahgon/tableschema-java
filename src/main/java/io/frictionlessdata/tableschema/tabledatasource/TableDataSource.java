package io.frictionlessdata.tableschema.tabledatasource;

import com.fasterxml.jackson.databind.node.ArrayNode;
import io.frictionlessdata.tableschema.Table;
import io.frictionlessdata.tableschema.exception.TableIOException;
import io.frictionlessdata.tableschema.inputstream.ByteOrderMarkStrippingInputStream;
import io.frictionlessdata.tableschema.util.JsonUtil;
import org.apache.commons.csv.CSVFormat;
import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Interface defining the structure holding data for a {@link Table}.
 *
 * Concrete implementations implement this interface to provide ways for creating a Table on
 * <ul>
 *     <li>JSON-encoded array data</li>
 *     <li>CSV-encoded data</li>
 *     <li>String arrays</li>
 *     <li>Instances of a Java Bean class</li>
 * </ul>
 *
 * This class and its subclasses will strip Unicode BOMs from the input data
 */
public interface TableDataSource {

    String UTF16_BOM = "\ufeff";

    String UTF8_BOM = "\u00ef\u00bb\u00bf";

    /**
     * Returns an Iterator that returns String arrays containing
     * one row of data each.
     * @return Iterator over the data
     */
    Iterator<String[]> iterator();

    /**
     * Returns the data headers if no headers were set or the set headers
     * @return Column headers as a String array
     */
    String[] getHeaders();

    /**
     * Returns the whole data as a List of String arrays, each List entry is one row
     * @return List containing the data
     * @throws Exception thrown if reading the data fails
     */
    List<String[]> getDataAsStringArray() throws Exception;

    /**
     * Signals whether extracted headers can be trusted (CSV with header row) or not
     * (JSON array of JSON objects where null values are omitted).
     * @return true if extracted headers can be trusted, false otherwise
     */
    boolean hasReliableHeaders();

    /**
     * Factory method to instantiate either a JsonArrayDataSource or a
     * CsvDataSource based on input format
     * @return DataSource created from input String
     */
    static TableDataSource fromSource(String input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Factory method to instantiate either a {@link JsonArrayTableDataSource} or a
     * {@link CsvTableDataSource} based on input format
     * @return DataSource created from input File
     */
    static TableDataSource fromSource(File input, File workDir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Factory method to instantiate either a {@link JsonArrayTableDataSource} or a
     * {@link CsvTableDataSource}  based on input format
     * @return DataSource created from input String
     */
    static TableDataSource fromSource(InputStream input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String getFileContents(String path, File workDir) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Use the {@link ByteOrderMarkStrippingInputStream} class to read from the provided {@link java.io.InputStream}
     * and strip the BOM if found. Use the found BOM to determine the UTF dialect if any and read big/little endian
     * conform
     * @param is InputStream to read from
     * @return Contents of the InputStream as a String
     */
    static String readSkippingBOM(InputStream is) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CSVFormat getDefaultCsvFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String trimBOM(String input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //https://docs.oracle.com/javase/tutorial/essential/io/pathOps.html
    static Path toSecure(Path testPath, Path referencePath) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the standard {@link Charset} (encoding) to use if none is specified. According to the Datapackage
     * specs, this should not be the platform default, but UTF-8: "specify the character encoding of the
     * resource’s data file. The values should be one of the “Preferred MIME Names” for a character encoding
     * registered with IANA . If no value for this key is specified then the default is UTF-8."
     * From: https://specs.frictionlessdata.io/data-resource/#metadata-properties
     *
     * We assume the same should apply for Tables.
     *
     * @return the default Charset
     */
    public static Charset getDefaultEncoding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Data format, currently either CSV or JSON. Formats like Excel are not supported
     */
    enum Format {

        FORMAT_CSV("csv"), FORMAT_JSON("json");

        private static final Map<String, Format> lookup = new HashMap<>();

        private final String label;

        Format(String label) {
            this.label = label;
        }

        public String getLabel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Format byName(String label) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /*
            Populate lookup dict at load time
         */
        static {
            for (Format env : Format.values()) {
                lookup.put(env.getLabel(), env);
            }
        }
    }
}
