import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Library {

    private static final double FINE_PER_DAY = 2.0;
    private static final int MAX_DAYS = 14;

    private List<Book> books;
    private List<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
        loadSampleData();
    }

    private void loadSampleData() {
        books.add(new Book(101, "The Alchemist", "Paulo Coelho", "Fiction"));
        books.add(new Book(102, "Clean Code", "Robert C. Martin", "Technology"));
        books.add(new Book(103, "Atomic Habits", "James Clear", "Self-Help"));
        books.add(new Book(104, "Harry Potter and the Sorcerers Stone", "J.K. Rowling", "Fantasy"));
        books.add(new Book(105, "The Great Gatsby", "F. Scott Fitzgerald", "Classic"));

        users.add(new User("U001", "Aarav Sharma", "aarav@gmail.com"));
        users.add(new User("U002", "Priya Nair", "priya@gmail.com"));
        users.add(new User("U003", "Rohan Mehta", "rohan@gmail.com"));
    }

    public void addBook(int id, String title, String author, String genre) {
        for (Book b : books) {
            if (b.getBookId() == id) {
                System.out.println("A book with ID " + id + " already exists.");
                return;
            }
        }
        books.add(new Book(id, title, author, genre));
        System.out.println("Book '" + title + "' added successfully.");
    }

    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library yet.");
            return;
        }
        System.out.println("\n--- All Books ---");
        System.out.printf("  %-6s | %-35s | %-20s | %-15s | %s%n",
            "ID", "Title", "Author", "Genre", "Status");
        System.out.println("  " + "-".repeat(100));
        for (Book b : books) {
            b.printDetails();
        }
        System.out.println("  Total: " + books.size() + " books");
    }

    public void issueBook(int bookId, String userId) {
        Book book = findBook(bookId);
        if (book == null) {
            System.out.println("Book with ID " + bookId + " not found.");
            return;
        }

        if (book.isIssued()) {
            System.out.println("This book is already issued to user: " + book.getIssuedToUserId());
            return;
        }

        User user = findUser(userId);
        if (user == null) {
            System.out.println("User with ID " + userId + " not found.");
            return;
        }

        String today = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
        book.setIssued(true);
        book.setIssuedToUserId(userId);
        book.setIssuedDate(today);

        System.out.println("Book '" + book.getTitle() + "' issued to " + user.getName() + " on " + today);
        System.out.println("Please return within " + MAX_DAYS + " days to avoid a fine.");
    }

    public void returnBook(int bookId) {
        Book book = findBook(bookId);
        if (book == null) {
            System.out.println("Book with ID " + bookId + " not found.");
            return;
        }

        if (!book.isIssued()) {
            System.out.println("This book was not issued.");
            return;
        }

        double fine = calculateFine(book.getIssuedDate());

        String borrowerName = "Unknown";
        User user = findUser(book.getIssuedToUserId());
        if (user != null) {
            borrowerName = user.getName();
        }

        book.setIssued(false);
        book.setIssuedToUserId(null);
        book.setIssuedDate(null);

        System.out.println("Book '" + book.getTitle() + "' returned by " + borrowerName + ".");
        if (fine > 0) {
            System.out.printf("Late return fine: Rs %.2f%n", fine);
        } else {
            System.out.println("No fine. Returned on time.");
        }
    }

    public double calculateFine(String issuedDateStr) {
        LocalDate issuedDate = LocalDate.parse(issuedDateStr);
        LocalDate today = LocalDate.now();
        long daysKept = ChronoUnit.DAYS.between(issuedDate, today);

        if (daysKept > MAX_DAYS) {
            long daysLate = daysKept - MAX_DAYS;
            return daysLate * FINE_PER_DAY;
        }
        return 0.0;
    }

    public void viewAllUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }
        System.out.println("\n--- Registered Users ---");
        for (User u : users) {
            u.printDetails();
        }
    }

    private Book findBook(int bookId) {
        for (Book b : books) {
            if (b.getBookId() == bookId) {
                return b;
            }
        }
        return null;
    }

    private User findUser(String userId) {
        for (User u : users) {
            if (u.getUserId().equalsIgnoreCase(userId)) {
                return u;
            }
        }
        return null;
    }
}
