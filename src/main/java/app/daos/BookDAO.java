package app.daos;
import app.Thread.Singleton;
import app.annotation.VeryImportant;
import app.entities.Book;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.time.Year;
import java.util.List;

@VeryImportant

public class BookDAO {

    private final EntityManagerFactory emf ;
    //private final Singleton singleton;

    public BookDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void createBook(Book book) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.persist(book);
            em.getTransaction().commit();
        } catch (Exception ex) {
            throw new RuntimeException("Error creating a new Parcel ", ex);
        }
    }

    public Book readBook(int id) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.find(Book.class, id);
        } catch (Exception ex) {
            throw new RuntimeException("Error reading a Parcel ", ex);
        }
    }
    public void updateBook(Book updatedBook) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.merge(updatedBook);
            em.getTransaction().commit();
        }
    }
    public boolean deleteBook(int id) {
        try (EntityManager em = emf.createEntityManager()) {
            Book book = em.find(Book.class, id);
            em.getTransaction().begin();
            em.remove(book);
            em.getTransaction().commit();
            return true;
        } catch (Exception ex) {
            throw new RuntimeException("Error deleting a Parcel ", ex);
        }
    }

    public List<Book> readAllBooks() {
        try (EntityManager em = emf.createEntityManager()) {
            TypedQuery<Book> query = em.createQuery("select b from Book b", Book.class);
            return query.getResultList();
        } catch (Exception ex) {
            throw new RuntimeException("Error listing all books ", ex);
        }
    }

    public double averagePublishedYear() {
        try (EntityManager em = emf.createEntityManager()) {
            TypedQuery<Book> query = em.createQuery("select b from Book b", Book.class);
            List<Book> books = query.getResultList();
            return books.stream()
                    .mapToDouble(Book::getPublishedYear)
                    .average()
                    .orElse(0.0);
        }catch (Exception ex) {
            throw new RuntimeException("Error averaging published year ", ex);
        }
    }

    public double averagePublishedYearByAuthor(String author) {
        try (EntityManager em = emf.createEntityManager()) {
            TypedQuery<Double> query = em.createQuery(
                    "SELECT AVG(b.publishedYear) FROM Book b WHERE b.author = :author", Double.class
            );
            query.setParameter("author", author.toLowerCase());
            Double avg = query.getSingleResult();
            return avg != null ? avg : 0.0; // handle case with no books for this author
        } catch (Exception ex) {
            throw new RuntimeException("Error averaging published year by author ", ex);
        }
    }

    public long countBooksByAuthor(String author) {
        try (EntityManager em = emf.createEntityManager()) {
            TypedQuery<Long> query = em.createQuery("select count (b) FROM Book b WHERE b.author = :author "
                    , Long.class);
            query.setParameter("author", author.toLowerCase());
            Long count = query.getSingleResult();
            return count != null ? count : 0L;
        } catch (Exception ex) {
            throw new RuntimeException("Error count by author ", ex);
        }
    }

    public List<String> findOldestBookTitles() {
        try (EntityManager em = emf.createEntityManager()) {
            // JPQL query: select titles of books with the minimum publishedYear
            TypedQuery<String> query = em.createQuery(
                    "SELECT b.title FROM Book b WHERE b.publishedYear = (" +
                            "SELECT MIN(b2.publishedYear) FROM Book b2" +
                            ")", String.class
            );

            return query.getResultList(); // returns all titles with the oldest year
        } catch (Exception ex) {
            throw new RuntimeException("Error finding oldest book titles ", ex);
        }
    }

    public Book findTheMostRecentBook() {
        try (EntityManager em = emf.createEntityManager()) {
            TypedQuery<Book> query = em.createQuery(
                    "SELECT b FROM Book b ORDER BY b.publishedYear DESC", Book.class
            );
            query.setMaxResults(1); // Kun den nyeste bog

            // Får resultat liste og returere det første element eler null hvis det er tomt
            List<Book> result = query.getResultList();
            return result.isEmpty() ? null : result.get(0);
        }
    }

    public int sumPublishedYears() {
        try (EntityManager em = emf.createEntityManager()) {
            TypedQuery<Long> query = em.createQuery("SELECT SUM(b.publishedYear) FROM Book b", Long.class);
            Long sum = query.getSingleResult();
            return sum != null ? sum.intValue() : 0;
        }catch (Exception ex) {
            throw new RuntimeException("Error sum published years ", ex);
        }
    }




}
