package kz.kaznu.exception;

public class CannotDispenseException extends RuntimeException {
    public CannotDispenseException(String message) {
        super(message);
    }
}
