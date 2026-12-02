package software.ulpgc.katas.infraestructure.adapters;

public class InvalidSourceException extends RuntimeException {
    public InvalidSourceException(String message) {
        super(message);
    }
}
