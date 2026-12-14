package DeckBuilder.exceptions;

public class NoSuchRegisteredAPIException extends RuntimeException {
    public NoSuchRegisteredAPIException(String message) {
        super(message);
    }
}
