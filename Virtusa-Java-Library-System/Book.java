public class Book {

    private int bookId;
    private String title;
    private String author;
    private String genre;
    private boolean isIssued;
    private String issuedToUserId;
    private String issuedDate;

    public Book(int bookId, String title, String author, String genre) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isIssued = false;
        this.issuedToUserId = null;
        this.issuedDate = null;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public String getIssuedToUserId() {
        return issuedToUserId;
    }

    public String getIssuedDate() {
        return issuedDate;
    }

    public void setIssued(boolean issued) {
        this.isIssued = issued;
    }

    public void setIssuedToUserId(String userId) {
        this.issuedToUserId = userId;
    }

    public void setIssuedDate(String date) {
        this.issuedDate = date;
    }

    public void printDetails() {
        String status = isIssued ? "Issued (to: " + issuedToUserId + ")" : "Available";
        System.out.printf("  ID: %-5d | %-35s | %-20s | %-15s | %s%n",
            bookId, title, author, genre, status);
    }
}
