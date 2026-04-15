import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static Library library = new Library();

    public static void main(String[] args) {
        System.out.println("==============================");
        System.out.println("  Library Management System");
        System.out.println("==============================");

        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleAddBook();
                    break;
                case "2":
                    library.viewAllBooks();
                    break;
                case "3":
                    handleIssueBook();
                    break;
                case "4":
                    handleReturnBook();
                    break;
                case "5":
                    library.viewAllUsers();
                    break;
                case "6":
                    running = false;
                    System.out.println("\nGoodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Enter a number between 1 and 6.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n================================");
        System.out.println("         MAIN MENU");
        System.out.println("================================");
        System.out.println("  1. Add Book");
        System.out.println("  2. View All Books");
        System.out.println("  3. Issue Book");
        System.out.println("  4. Return Book");
        System.out.println("  5. View All Users");
        System.out.println("  6. Exit");
        System.out.println("================================");
        System.out.print("Enter choice: ");
    }

    private static void handleAddBook() {
        System.out.println("\n--- Add New Book ---");

        System.out.print("Enter Book ID (number): ");
        String idInput = scanner.nextLine().trim();
        int bookId;
        try {
            bookId = Integer.parseInt(idInput);
        } catch (NumberFormatException e) {
            System.out.println("Invalid Book ID. Must be a number.");
            return;
        }

        System.out.print("Enter Title: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("Title cannot be empty.");
            return;
        }

        System.out.print("Enter Author: ");
        String author = scanner.nextLine().trim();
        if (author.isEmpty()) {
            System.out.println("Author cannot be empty.");
            return;
        }

        System.out.print("Enter Genre (e.g., Fiction, Technology, Science): ");
        String genre = scanner.nextLine().trim();
        if (genre.isEmpty()) {
            genre = "General";
        }

        library.addBook(bookId, title, author, genre);
    }

    private static void handleIssueBook() {
        System.out.println("\n--- Issue Book ---");

        library.viewAllBooks();
        library.viewAllUsers();

        System.out.print("\nEnter Book ID to issue: ");
        String bookIdInput = scanner.nextLine().trim();
        int bookId;
        try {
            bookId = Integer.parseInt(bookIdInput);
        } catch (NumberFormatException e) {
            System.out.println("Invalid Book ID.");
            return;
        }

        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine().trim();
        if (userId.isEmpty()) {
            System.out.println("User ID cannot be empty.");
            return;
        }

        library.issueBook(bookId, userId);
    }

    private static void handleReturnBook() {
        System.out.println("\n--- Return Book ---");
        library.viewAllBooks();

        System.out.print("\nEnter Book ID to return: ");
        String bookIdInput = scanner.nextLine().trim();
        int bookId;
        try {
            bookId = Integer.parseInt(bookIdInput);
        } catch (NumberFormatException e) {
            System.out.println("Invalid Book ID.");
            return;
        }

        library.returnBook(bookId);
    }
}
