/**
 * Main class to demonstrate the library system
 */
public class LibrarySystem {
    public static void main(String[] args) {
        // Create library
        Library library = new Library();

        // Create books
        Book book1 = new Book("1984", "George Orwell", 1949, 29.90, true);
        Book book2 = new Book("Dom Casmurro", "Machado de Assis", 1899, 25.50, true);
        Book book3 = new Book("O Cortiço", "Aluísio Azevedo", 1890, 22.00, true);
        Book book4 = new Book("Java: Como Programar", "Paul Deitel", 2016, 89.90, true);

        // Add books to library
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);

        System.out.println("=== LIBRARY SYSTEM ===\n");

        // List all books
        library.listAllBooks();

        // Calculate total value
        System.out.println("Total value of books: R$ " + String.format("%.2f", library.getTotalValue()));
        System.out.println();

        // Borrow a book
        System.out.println("Borrowing the book '1984'...");
        book1.borrow();

        // List available books
        library.listAvailableBooks();

        // Find a book
        System.out.println("\nSearching for book 'Dom Casmurro':");
        Book foundBook = library.findBookByTitle("Dom Casmurro");
        if (foundBook != null) {
            System.out.println("Book found: " + foundBook.getTitle() + " - " + foundBook.getAuthor());
            System.out.println("Book age: " + foundBook.getAge(2025) + " years");
        }

        // Apply discount
        System.out.println("\nApplying 15% discount to 'Java: Como Programar'");
        System.out.println("Price before: R$ " + String.format("%.2f", book4.getPrice()));
        book4.applyDiscount(15);
        System.out.println("Price after discount: R$ " + String.format("%.2f", book4.getPrice()));

        // Return a book
        System.out.println("\nReturning the book '1984'...");
        book1.returnBook();

        // List available books again
        library.listAvailableBooks();

        // Library info
        System.out.println("\nLibrary info:");
        System.out.println("Book count: " + library.getBookCount());
        System.out.println("Max capacity: " + library.getMaxCapacity());
    }
}
