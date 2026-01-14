package org.project4.adapter.db;

import javax.persistence.*;
import org.project4.core.domain.Book;

@Entity
@Table(name = "book")
public class BookEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String name;

    protected BookEntity() {
        // constructeur requis par JPA
    }

    public BookEntity(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Book toBook() {
        Book domainBook = new Book();
        mapToDomain(domainBook);
        return domainBook;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /* =======================
       Méthode interne
       ======================= */

    private void mapToDomain(Book book) {
        book.setId(this.id);
        book.setName(this.name);
    }
}
