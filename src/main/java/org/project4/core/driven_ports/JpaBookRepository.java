package org.project4.core.driven_ports;

import org.project4.adapter.db.BookEntity;
import org.project4.adapter.db.HAAJpaRepository;
import org.project4.core.domain.Book;
import org.project4.core.domain.BookDoesNotExistException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class JpaBookRepository implements BookRepository {

    @Autowired
    private HAAJpaRepository haaJpaRepository;
    @Override
    public Book findById(Long id) {
        Optional<BookEntity> bookEntityOptional = haaJpaRepository.findById(id);
        BookEntity bookEntity = bookEntityOptional.orElseThrow(BookDoesNotExistException::new);
        return bookEntity.toBook();
    }
}