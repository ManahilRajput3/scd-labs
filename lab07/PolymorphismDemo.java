import java.util.List;

public class PolymorphismDemo {
    public static void main(String[] args) {
        List<LibraryItem> shelf = List.of(
                new Book("The Pragmatic Programmer", "B-017"),
                new DVD("Inception", "D-031"),
                new Magazine("Time", "M-208")
        );

        for (LibraryItem item : shelf) {
            System.out.println(item + ": loan period = "
                    + item.getLoanPeriodDays() + " days");
        }

        // The next line is left commented out on purpose:
        // LibraryItem untyped = new LibraryItem("Untyped Item", "X-000");
        // Compiler error: "LibraryItem is abstract; cannot be instantiated"
    }
}
