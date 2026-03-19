package dk.zealand.bugbusters.exception;

import java.util.List;

public class ValidationException extends RuntimeException {

    private final List<String> errors;

    public ValidationException(List<String> errors) {
        super("Validering fejlede");
        this.errors = errors;
    }

    public List<String> getErrors() {
        return errors;
    }
}