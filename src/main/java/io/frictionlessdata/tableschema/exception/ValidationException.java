package io.frictionlessdata.tableschema.exception;

import com.networknt.schema.ValidationMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ValidationException extends TableSchemaException {

    List<String> validationMessages = new ArrayList<>();

    List<Exception> wrappedExceptions = new ArrayList<>();

    public ValidationException(String msg) {
        super(msg);
    }

    public ValidationException(Exception ex) {
        wrappedExceptions.add(ex);
    }

    public ValidationException(String schemaName, Collection<ValidationMessage> messages) {
        this("Formal validation failed for Schema " + schemaName);
        addValidationMessages(messages);
    }

    public ValidationException(ValidationException exception) {
        this("Validation failed");
        wrappedExceptions.add(exception);
    }

    public ValidationException(Collection<ValidationException> exceptions) {
        this("Validation failed");
        wrappedExceptions.addAll(exceptions);
    }

    void addValidationMessage(ValidationMessage message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addValidationMessages(Collection<ValidationMessage> messages) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Exception> getWrappedExceptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getValidationMessages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Object> getMessages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
