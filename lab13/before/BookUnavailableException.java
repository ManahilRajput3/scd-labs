/**
 * Checked exception raised when a member asks for a book that has no copies left.
 */
public class BookUnavailableException extends Exception {

    /**
     * Creates the exception with a clear message.
     *
     * @param message describes which book is unavailable
     */
    public BookUnavailableException(String message) {
        super(message);
    }
}
