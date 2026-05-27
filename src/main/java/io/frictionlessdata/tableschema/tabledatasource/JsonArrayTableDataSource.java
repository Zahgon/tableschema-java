package io.frictionlessdata.tableschema.tabledatasource;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.google.common.collect.Iterators;
import io.frictionlessdata.tableschema.util.JsonUtil;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Implements a {@link TableDataSource} based on a Jackson {@link ArrayNode} holding JSON-encoded table.
 *
 * The outer structure is a JSON array, and each row in the tabular data is either:
 * - an {@link ObjectNode} where the key to each property is the row name and the value is the column value.
 * - an {@link ArrayNode} where the values are the column values.
 *
 * Since JSON objects might omit properties with a `null` value, it is hard to recreate the headers without
 * possibly missing some column names, and since in a JSON object, the order of properties need not be preserved,
 * it is not possible to recreate the header column order reliably. Recreating the headers is therefore a
 * very costly operation that has to iterate through the data to extract the column names.
 */
public class JsonArrayTableDataSource extends AbstractTableDataSource<ArrayNode> {

    public JsonArrayTableDataSource(InputStream inStream) throws IOException {
        try (InputStreamReader inputStreamReader = new InputStreamReader(inStream, StandardCharsets.UTF_8);
            BufferedReader br = new BufferedReader(inputStreamReader)) {
            String content = br.lines().collect(Collectors.joining("\n"));
            dataSource = JsonUtil.getInstance().createArrayNode(TableDataSource.trimBOM(content));
        }
    }

    public JsonArrayTableDataSource(ArrayNode json) {
        dataSource = json;
    }

    public JsonArrayTableDataSource(String json) {
        this(JsonUtil.getInstance().createArrayNode(TableDataSource.trimBOM(json)));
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
     * This is a very costly operation that iterates through the whole data to find the headers. See
     * https://github.com/frictionlessdata/specs/issues/656#issuecomment-574386328 for the background: missing
     * (== null) entries in the first entry sets of a JSON Table could lead to us missing header names.
     * @return the union of keys for each entry in the JSON array
     */
    @Override
    public String[] getHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Set<String> getColumnNames(ObjectNode node) {
        Set<String> columnNames = new LinkedHashSet<>();
        node.fieldNames().forEachRemaining(columnNames::add);
        return columnNames;
    }
}
