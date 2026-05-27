package io.frictionlessdata.tableschema.util;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReflectionUtil {

    public static BeanDescription getBeanDescription(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, String> getFieldNameMapping(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
