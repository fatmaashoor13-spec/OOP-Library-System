
import java.util.List;
import java.util.ArrayList;

public class Member {

    private String memberId;
    private String name;
    private int maxAllowed;
    private List<LibraryItem> borrowedItems;

    // Constructor
    public Member(String memberId, String name, int maxAllowed) {
        this.memberId = memberId;
        setName(name);
        setMaxAllowed(maxAllowed);
        this.borrowedItems = new ArrayList<>();
    }

    // Getters
    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public int getMaxAllowed() {
        return maxAllowed;
    }

    public List<LibraryItem> getBorrowedItems() {
        return new ArrayList<>(borrowedItems);
    }

    // Setters with Validation
    public void setMemberId(String memberId) {
        if (memberId == null || memberId.trim().isEmpty()) {
            throw new IllegalArgumentException("Member ID cannot be empty");
        }
        this.memberId = memberId;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public void setMaxAllowed(int maxAllowed) {
        if (maxAllowed <= 0) {
            throw new IllegalArgumentException("Max allowed must be positive");
        }
        this.maxAllowed = maxAllowed;
    }

    // Get borrowed items count
    public int getBorrowedCount() {
        return borrowedItems.size();
    }

    // Check if member can borrow more items
    public boolean canBorrowMore() {
        return borrowedItems.size() < maxAllowed;
    }

    // Helper method to add an item
    public void addBorrowedItem(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }

        if (!canBorrowMore()) {
            throw new IllegalStateException("Borrowing limit reached");
        }

        borrowedItems.add(item);
    }

    // Helper method to remove an item
    public void removeBorrowedItem(LibraryItem item) {
        borrowedItems.remove(item);
    }
}

