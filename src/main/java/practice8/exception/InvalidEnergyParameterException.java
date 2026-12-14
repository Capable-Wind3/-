package practice8.exception;

public class InvalidEnergyParameterException extends RuntimeException {

    public InvalidEnergyParameterException(String message) {
        super(message);
    }
}