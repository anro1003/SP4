package DeckBuilder.exceptions;

public class UnknownJSONDataTypeException extends RuntimeException {
    public UnknownJSONDataTypeException(String message) {
        super(message);
    }
}
