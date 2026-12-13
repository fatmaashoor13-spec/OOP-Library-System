
import java.util.Scanner;

public class Mainn {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Library library = new Library();

        int choice;

        do {

            System.out.println("\n===== Library Lending System =====");
            System.out.println("1. Add Item");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Item");
            System.out.println("4. Return Item");
            System.out.println("5. List Catalog");
            System.out.println("6. Report");
            System.out.println("7. Exit");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    addItem(library);
                    break;

                case 2:
                    addMember(library);
                    break;

                case 3:
                    borrowItem(library);
                    break;

                case 4:
                    returnItem(library);
                    break;

                case 5:
                    library.listCatalog();
                    break;

                case 6:
                    library.printReport();
                    break;

                case 7:
                    System.out.println("Thank you for using the library system!");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter 1-7.");
            }

        } while (choice != 7);

        scanner.close();
    }

    // Read integer safely
    public static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    // Add Item
    public static void addItem(Library library) {

        System.out.println("\nChoose Item Type:");
        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");

        int type = readInt("Enter type: ");

        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        try {

            LibraryItem item;

            if (type == 1) {

                System.out.print("Enter author: ");
                String author = scanner.nextLine();

                int pages = readInt("Enter number of pages: ");

                item = new Book(title, author, pages);

            } else if (type == 2) {

                int issueNumber = readInt("Enter issue number: ");

                item = new Magazine(title, issueNumber);

            } else if (type == 3) {

                int runtimeMinutes = readInt("Enter runtime in minutes: ");

                item = new DVD(title, runtimeMinutes);

            } else {

                System.out.println("Invalid item type!");
                return;
            }

            library.addItem(item);

            System.out.println("Item added successfully!");
            System.out.println("Item ID: " + item.getId());

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Add Member
    public static void addMember(Library library) {

        System.out.print("Enter member ID: ");
        String memberId = scanner.nextLine();

        System.out.print("Enter member name: ");
        String name = scanner.nextLine();

        int maxAllowed = readInt("Enter maximum allowed items: ");

        try {

            Member member = new Member(memberId, name, maxAllowed);

            library.addMember(member);

            System.out.println("Member added successfully!");

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Borrow Item
    public static void borrowItem(Library library) {

        System.out.print("Enter member ID: ");
        String memberId = scanner.nextLine();

        System.out.print("Enter item ID: ");
        String itemId = scanner.nextLine();

        try {

            library.borrowItem(memberId, itemId);

            System.out.println("Item borrowed successfully!");

        } catch (LibraryException e) {

            System.out.println("Borrowing failed: " + e.getMessage());
        }
    }

    // Return Item
    public static void returnItem(Library library) {

        System.out.print("Enter member ID: ");
        String memberId = scanner.nextLine();

        System.out.print("Enter item ID: ");
        String itemId = scanner.nextLine();

        try {

            library.returnItem(memberId, itemId);

            System.out.println("Item returned successfully!");

        } catch (LibraryException e) {

            System.out.println("Returning failed: " + e.getMessage());
        }
    }
}
