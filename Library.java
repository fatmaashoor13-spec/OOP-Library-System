
import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;

public class Library {

    // Store all library items using their IDs
    private Map<String, LibraryItem> catalog;

    // Store all members using their IDs
    private Map<String, Member> members;

    // Store IDs of currently borrowed items
    private Set<String> borrowedIds;

    // Constructor
    public Library() {
        catalog = new HashMap<>();
        members = new HashMap<>();
        borrowedIds = new HashSet<>();
    }

    // Add an item to the catalog
    public void addItem(LibraryItem item) {

        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }

        catalog.put(item.getId(), item);
    }

    // Add a member to the library
    public void addMember(Member m) {

        if (m == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }

        members.put(m.getMemberId(), m);
    }

    // Borrow an item
    public void borrowItem(String memberId, String itemId)
            throws LibraryException {

        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        // Check if member exists
        if (member == null) {
            throw new LibraryException("Member does not exist");
        }

        // Check if item exists
        if (item == null) {
            throw new LibraryException("Item does not exist");
        }

        // Check if item is already borrowed
        if (item.isBorrowed()) {
            throw new LibraryException("Item is already borrowed");
        }

        // Check borrowing limit
        if (!member.canBorrowMore()) {
            throw new LibraryException("Member reached borrowing limit");
        }

        // Update item status
        item.markBorrowed();

        // Add item to member's list
        member.addBorrowedItem(item);

        // Add item ID to borrowed set
        borrowedIds.add(itemId);
    }

    // Return an item
    public void returnItem(String memberId, String itemId)
            throws LibraryException {

        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        // Check if member exists
        if (member == null) {
            throw new LibraryException("Member does not exist");
        }

        // Check if item exists
        if (item == null) {
            throw new LibraryException("Item does not exist");
        }

        // Check if member actually holds this item
        if (!member.getBorrowedItems().contains(item)) {
            throw new LibraryException(
                    "This member does not hold this item"
            );
        }

        // Mark item as returned
        item.markReturned();

        // Remove item from member's list
        member.removeBorrowedItem(item);

        // Remove item ID from borrowed set
        borrowedIds.remove(itemId);
    }

    // Display all catalog items
    public void listCatalog() {

        for (LibraryItem item : catalog.values()) {
            item.displayInfo();
        }
    }

    // Print library report
    public void printReport() {

        System.out.println("===== Library Report =====");

        System.out.println("Total items: " + catalog.size());

        System.out.println("Currently borrowed: " + borrowedIds.size());

        System.out.println("Borrowed IDs: " + borrowedIds);

        int bookCount = 0;
        int magazineCount = 0;
        int dvdCount = 0;

        for (LibraryItem item : catalog.values()) {

            if (item instanceof Book) {
                bookCount++;
            }
            else if (item instanceof Magazine) {
                magazineCount++;
            }
            else if (item instanceof DVD) {
                dvdCount++;
            }
        }

        System.out.println("Books: " + bookCount);
        System.out.println("Magazines: " + magazineCount);
        System.out.println("DVDs: " + dvdCount);

        System.out.println(
                "Total items ever created: "
                        + LibraryItem.getTotalItemsCreated()
        );

        System.out.println("==========================");
    }
}

