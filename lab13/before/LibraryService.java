import java.util.HashMap;
import java.util.Map;

/**
 * Keeps track of how many copies of each book the library holds and
 * handles adding, issuing and returning books.
 */
public class LibraryService {

    /** Catalogue: book title mapped to the copies currently available. */
    private final Map<String, Integer> catalogue = new HashMap<>();

    /** Creates an empty library service with no books in the catalogue. */
    public LibraryService() {
    }

    /**
     * Adds copies of a book to the catalogue.
     *
     * @param title  the title of the book
     * @param copies how many copies to add
     * @return the total number of copies available after adding
     */
    public int addBook(String title, int copies) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be blank.");
        }
        catalogue.merge(title, copies, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Removes the book from the catalogue and hands it to the member.
     *
     * @param title the title of the book to issue
     * @return the issued Book object
     */
    public int issueBook(String title) throws BookUnavailableException {
        if (catalogue.getOrDefault(title, 0) <= 0) {
            throw new BookUnavailableException("'" + title + "' has no copies available.");
        }
        catalogue.merge(title, -1, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Returns one copy of the given title to the catalogue.
     *
     * @param title the title of the book being returned
     * @return the title of the returned book
     */
    public int returnBook(String title) {
        catalogue.merge(title, 1, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Tells how many copies of a title were ever added.
     *
     * @param title the title to look up
     * @return the total copies ever added
     */
    public int getCopies(String title) {
        return catalogue.getOrDefault(title, 0);
    }
}
