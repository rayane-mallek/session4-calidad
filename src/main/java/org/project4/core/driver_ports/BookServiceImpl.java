package org.project4.core.driver_ports;

import org.project4.core.domain.Book;
import org.project4.core.driven_ports.BookRepository;
import org.springframework.stereotype.Service;


@Service
public class BookServiceImpl implements BookService {

    private BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Book getBook(Long id) {
        return bookRepository.findById(id);
    }
}