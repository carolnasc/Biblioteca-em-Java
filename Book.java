/**
 * Represents a book in the library system
 */
public class Book {
    private String title;
    private String author;
    private int publicationYear;
    private double price;
    private boolean available;

    /**
     * Constructor with all parameters
     */
    public Book(String title, String author, int publicationYear, double price, boolean available) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.price = price;
        this.available = available;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    /**
     * Marks the book as borrowed
     */
    public void borrow() {
        this.available = false;
    }

    /**
     * Marks the book as returned
     */
    public void returnBook() {
        this.available = true;
    }

    /**
     * Returns the age of the book
     * @param currentYear current year to calculate age
     * @return age in years
     */
    public int getAge(int currentYear) {
        return currentYear - this.publicationYear;
    }

    /**
     * Applies a discount to the book price
     * @param percent discount percent (e.g., 10 for 10%)
     */
    public void applyDiscount(double percent) {
        if (percent > 0 && percent <= 100) {
            this.price = this.price - (this.price * percent / 100);
        }
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", publicationYear=" + publicationYear +
                ", price=" + price +
                ", available=" + available +
                '}';
    }
}
