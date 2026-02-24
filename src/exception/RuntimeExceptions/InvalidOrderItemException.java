package exception.RuntimeExceptions;

public class InvalidOrderItemException extends BusinessException {
    public InvalidOrderItemException(String message) {
        super(message);
    }

    public InvalidOrderItemException(String message, Throwable cause) {
        super(message, cause);
    }
}
