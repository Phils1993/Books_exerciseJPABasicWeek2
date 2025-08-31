import app.config.HibernateConfig;
import app.daos.BookDAO;
import app.entities.Book;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;

import static app.ISBN.ISBNValidator.generateValidISBN13;
import static app.config.HibernateConfig.emf;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();
        BookDAO bookDAO = new BookDAO(emf);

       createBook();

       // all books printed out
       List<Book> allBooks = bookDAO.readAllBooks();
        System.out.println("All Books:");
        allBooks.forEach(System.out::println);

        // Average publication year of all books
        double avgYear = bookDAO.averagePublishedYear();
        System.out.println("\nAverage publication year (all books): " + avgYear);

        // Average publication year of books by George Orwell
        double avgOrwell = bookDAO.averagePublishedYearByAuthor("George Orwell");
        System.out.println("Average publication year (George Orwell): " + avgOrwell);

        // count books by author
        long countRowling = bookDAO.countBooksByAuthor("J.K. Rowling");
        System.out.println("Sum of books by: J.K. Rowling: " + countRowling);

        // Oldest book(s)
        List<String> oldestBooks = bookDAO.findOldestBookTitles();
        System.out.println("Oldest book(s): " + String.join(", ", oldestBooks));

        // Most recently published book
        Book newestBook = bookDAO.findTheMostRecentBook();
        if (newestBook != null) {
            System.out.println("Most recently published book: " + newestBook.getTitle() + " (" + newestBook.getPublishedYear() + ")");
        }

        // Sum of publication years
        int sumYears = bookDAO.sumPublishedYears();
        System.out.println("Sum of publication years: " + sumYears);

        // Update a book
        updateBook(7, "Datamatiker EK udd.");

        deleteBook(10);

        listAllBooks();

        emf.close();
    }

    private static void createBook() {
        BookDAO bookDAO = new BookDAO(emf);

        List<Book> books = List.of(
                Book.builder().title("Harry Potter 1").author("J.K. Rowling").isbn("9780747532699").publishedYear(1997).build(),
                Book.builder().title("Harry Potter 2").author("J.K. Rowling").isbn("9780747538493").publishedYear(1998).build(),
                Book.builder().title("Harry Potter 3").author("J.K. Rowling").isbn("9780747542155").publishedYear(1999).build(),
                Book.builder().title("1984").author("George Orwell").isbn("9780451524935").publishedYear(1949).build(),
                Book.builder().title("Animal Farm").author("George Orwell").isbn("9780451526342").publishedYear(1945).build(),
                Book.builder().title("Homage to Catalonia").author("George Orwell").isbn("9780156421171").publishedYear(1938).build(),
                Book.builder().title("Down and Out in Paris & London").author("George Orwell").isbn(generateValidISBN13("978014118506")).publishedYear(1933).build(),
                Book.builder().title("The Hobbit").author("J.R.R. Tolkien").isbn("9780547928227").publishedYear(1937).build(),
                Book.builder().title("The Silmarillion").author("J.R.R. Tolkien").isbn("9780618126989").publishedYear(1977).build(),
                Book.builder().title("Modern Guide to AI").author("AI Author").isbn(generateValidISBN13("978999999999")).publishedYear(2024).build()
        );

        for (Book book : books) {
            bookDAO.createBook(book);
            System.out.println("Inserted: " + book.getTitle());
        }

        System.out.println("All books inserted successfully!");
    }

    public static void updateBook(int id, String newTitle) {
        BookDAO bookDAO = new BookDAO(emf);
        Book book = bookDAO.readBook(id);
        if (book != null) {
            book.setTitle(newTitle);
            bookDAO.updateBook(book);
            System.out.println("Updated book: " + book);
        } else {
            System.out.println("Book with ID " + id + " not found for update.");
        }
    }

    public Book readBook(int id) {
        BookDAO bookDAO = new BookDAO(emf);
        Book book = bookDAO.readBook(id);
        if (book != null) {
            System.out.println("Read book: " + book);
        } else {
            System.out.println("Book with ID " + id + " not found.");
        }
        return book;
    }

    // DELETE a book
    public static void deleteBook(int id) {
        BookDAO bookDAO = new BookDAO(emf);
        boolean deleted = bookDAO.deleteBook(id);
        System.out.println("Deleted book with ID " + id + ": " + deleted);
    }

    // LIST all books
    public static void listAllBooks() {
        BookDAO bookDAO = new BookDAO(emf);
        bookDAO.readAllBooks().forEach(System.out::println);
    }

}

