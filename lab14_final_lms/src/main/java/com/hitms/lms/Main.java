package com.hitms.lms;

/**
 * Demonstration driver for the Library Management System.
 */
public class Main {

    private static final int DAYS_OVERDUE = 12;

    /**
     * Runs the demo: add, issue, return, factory, singleton and overdue alert.
     *
     * @param args command line arguments (unused)
     */
    public static void main(String[] args) {
        LibraryService service = new LibraryService();
        LibraryDatabase database = LibraryDatabase.getInstance();
        FineCalculator fines = new FineCalculator();

        System.out.println("=== Library Management System demo ===");
        System.out.println("Added 'Design Patterns': copies = " + service.addBook("Design Patterns", 4));

        try {
            System.out.println("Issued 'Design Patterns': copies left = " + service.issueBook("Design Patterns"));
            System.out.println("Returned 'Design Patterns': copies now = " + service.returnBook("Design Patterns"));
            service.issueBook("Missing Title");
        } catch (BookUnavailableException e) {
            System.out.println("Issue failed: " + e.getMessage());
        }

        LibraryItem dvd = LibraryItemFactory.createLibraryItem("magazine", "Time", "M-208");
        database.records.put("M-208", dvd.toString());
        System.out.println("Factory created " + dvd.getClass().getSimpleName() + ": " + dvd
                + " -> loan period " + dvd.getLoanPeriodDays() + " days");
        System.out.println("Database holds: " + database.records);

        Loan loan = new Loan(dvd, "Sara Ahmed");
        loan.addObserver((item, member) -> System.out.println("[SMS] " + member
                + ", please return '" + item + "' -- it is overdue. Fine so far: Rs. "
                + fines.calculateFine(DAYS_OVERDUE) + " (" + DAYS_OVERDUE + " days overdue)"));
        loan.notifyOverdue();
    }
}
