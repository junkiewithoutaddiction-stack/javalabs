package delivery;

// непроверяемое
public class InvalidPizzaCountException extends RuntimeException {
    public InvalidPizzaCountException(String message) {
        super(message);
    }
}