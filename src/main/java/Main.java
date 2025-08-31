import app.config.HibernateConfig;
import app.daos.BookDAO;
import app.entities.Book;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();

        BookDAO bookDAO = new BookDAO(emf);
        List<Book> books = List.of(
                Book.builder().title("Harry Potter 1").author("J.K. Rowling").isbn("9780747532699").publishedYear(1997).build(),
                Book.builder().title("Harry Potter 2").author("J.K. Rowling").isbn("9780747538493").publishedYear(1998).build(),
                Book.builder().title("Harry Potter 3").author("J.K. Rowling").isbn("9780747542155").publishedYear(1999).build(),
                Book.builder().title("1984").author("George Orwell").isbn("9780451524935").publishedYear(1949).build(),
                Book.builder().title("Animal Farm").author("George Orwell").isbn("9780451526342").publishedYear(1945).build(),
                Book.builder().title("Homage to Catalonia").author("George Orwell").isbn("9780156421171").publishedYear(1938).build(),
                Book.builder().title("Down and Out in Paris & London").author("George Orwell").isbn("9780141185105").publishedYear(1933).build(),
                Book.builder().title("The Hobbit").author("J.R.R. Tolkien").isbn("9780547928227").publishedYear(1937).build(),
                Book.builder().title("The Silmarillion").author("J.R.R. Tolkien").isbn("9780618126989").publishedYear(1977).build(),
                Book.builder().title("Modern Guide to AI").author("AI Author").isbn("9789999999999").publishedYear(2024).build()
        );

        for (Book book : books) {
            bookDAO.createBook(book);
            System.out.println("Inserted: " + book.getTitle());
        }

        System.out.println("All books inserted successfully!");

        emf.close();
    }
}

