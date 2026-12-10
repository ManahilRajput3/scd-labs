import java.util.ArrayList;
import java.util.List;

/** Subject that notifies registered observers when a loan is overdue. */
public class Loan {
    private final LibraryItem item;
    private final String memberName;
    private final List<LoanObserver> observers = new ArrayList<>();

    public Loan(LibraryItem item, String memberName) {
        this.item = item;
        this.memberName = memberName;
    }

    public void addObserver(LoanObserver observer) {
        observers.add(observer);
    }

    public void notifyOverdue() {
        for (LoanObserver observer : observers) {
            observer.onOverdue(item, memberName);
        }
    }

    public static void main(String[] args) {
        LibraryDatabase db = LibraryDatabase.getInstance();
        LibraryItem dvd = LibraryItemFactory.createLibraryItem("dvd", "Inception", "D-031");
        db.records.put("D-031", dvd.toString());

        Loan loan = new Loan(dvd, "Sara Ahmed");
        loan.addObserver((item, memberName) ->
                System.out.println("[SMS] " + memberName + ", please return '"
                        + item + "' -- it is overdue."));
        loan.notifyOverdue();
    }
}
