import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LibraryServiceTest {

    @Test
    void addBookIncreasesCopies() {
        LibraryService service = new LibraryService();
        assertEquals(3, service.addBook("Design Patterns", 3));
    }

    @Test
    void issueBookDecreasesCopies() throws BookUnavailableException {
        LibraryService service = new LibraryService();
        service.addBook("Design Patterns", 2);
        assertEquals(1, service.issueBook("Design Patterns"));
    }

    @Test
    void returnBookIncreasesCopies() throws BookUnavailableException {
        LibraryService service = new LibraryService();
        service.addBook("Design Patterns", 1);
        service.issueBook("Design Patterns");
        assertEquals(1, service.returnBook("Design Patterns"));
    }

    @Test
    void issueBookThrowsWhenUnavailable() {
        LibraryService service = new LibraryService();
        service.addBook("Design Patterns", 0);
        assertThrows(BookUnavailableException.class, () -> service.issueBook("Design Patterns"));
    }

    @Test
    void issueUnknownBookThrows() {
        LibraryService service = new LibraryService();
        assertThrows(BookUnavailableException.class, () -> service.issueBook("Missing Title"));
    }

    @Test
    void addingSameTitleTwiceAddsUpCopies() {
        LibraryService service = new LibraryService();
        service.addBook("Design Patterns", 2);
        assertEquals(6, service.addBook("Design Patterns", 4));
    }

    @Test
    void addBookRejectsBlankTitle() {
        LibraryService service = new LibraryService();
        assertThrows(IllegalArgumentException.class, () -> service.addBook("   ", 2));
    }
}
