/**
 * Base class for every item the library lends to its members.
 */
public abstract class LibraryItem {

    /** The title shown to library members. */
    protected final String title;

    /** The unique identifier of this item, for example B-001. */
    protected final String itemId;

    /**
     * Creates a library item.
     *
     * @param title  the title of the item
     * @param itemId the unique item identifier
     */
    protected LibraryItem(String title, String itemId) {
        this.title = title;
        this.itemId = itemId;
    }

    /**
     * Returns the number of hours this item type may be borrowed for.
     *
     * @return the loan period in hours
     */
    public abstract int getLoanPeriodDays();

    @Override
    public String toString() {
        return title + " (" + itemId + ")";
    }
}
