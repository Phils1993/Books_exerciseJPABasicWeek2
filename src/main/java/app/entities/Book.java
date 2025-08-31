package app.entities;


import app.ISBN.ISBNValidator;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false)
    private String isbn;

    @Column(nullable = false,  unique = true)
    private int publishedYear;


    @PrePersist
    @PreUpdate
    private void validateISBN() {
        if (!ISBNValidator.isValidISBN(this.isbn)) {
            throw new IllegalArgumentException("Invalid ISBN: " + this.isbn);
        }
    }

}
