package delivery;

// проверяемое
public class NoCourierException extends Exception {
    public NoCourierException(String message) {
        super(message);
    }
}