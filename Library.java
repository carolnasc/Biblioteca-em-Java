/**
 * Represents a library that manages books
 */
public class Library {
    private final Book[] books;
    private int bookCount;
    private static final int MAX_CAPACITY = 10;

    /**
     * Library constructor
     */
    public Library() {
        this.books = new Book[MAX_CAPACITY];
        this.bookCount = 0;
    }

    /**
     * Adds a book to the library
     * @param book book to add
     * @return true if added successfully, false if library is full
     */
    public boolean addBook(Book book) {
        if (bookCount < MAX_CAPACITY) {
            books[bookCount] = book;
            bookCount++;
            return true;
        }
        return false;
    }

    /**
     * Finds a book by title
     * @param title title to search
     * @return found book or null
     */
    public Book findBookByTitle(String title) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                return books[i];
            }
        }
        return null;
    }

    /**
     * Lists all available books
     */
    public void listAvailableBooks() {
        System.out.println("=== Available Books ===");
        boolean found = false;
        for (int i = 0; i < bookCount; i++) {
            if (books[i].isAvailable()) {
                System.out.println("Title: " + books[i].getTitle());
                System.out.println("Author: " + books[i].getAuthor());
                System.out.println("Year: " + books[i].getPublicationYear());
                System.out.println("Price: R$ " + String.format("%.2f", books[i].getPrice()));
                System.out.println("---");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books available at the moment.");
        }
    }

    /**
     * Calculates the total value of all books
     * @return total value
     */
    public double getTotalValue() {
        double total = 0;
        for (int i = 0; i < bookCount; i++) {
            total += books[i].getPrice();
        }
        return total;
    }

    /**
     * Lists all books (available and borrowed)
     */
    public void listAllBooks() {
        System.out.println("=== All Books in Library ===");
        if (bookCount == 0) {
            System.out.println("Library is empty.");
            return;
        }
        for (int i = 0; i < bookCount; i++) {
            System.out.println("Title: " + books[i].getTitle());
            System.out.println("Author: " + books[i].getAuthor());
            System.out.println("Year: " + books[i].getPublicationYear());
            System.out.println("Price: R$ " + String.format("%.2f", books[i].getPrice()));
            System.out.println("Status: " + (books[i].isAvailable() ? "Available" : "Borrowed"));
            System.out.println("---");
        }
    }

    /**
     * Returns the current book count
     * @return book count
     */
    public int getBookCount() {
        return bookCount;
    }

    /**
     * Returns the max capacity
     * @return max capacity
     */
    public int getMaxCapacity() {
        return MAX_CAPACITY;
    }
}
