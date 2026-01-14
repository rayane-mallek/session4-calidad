package org.project4.core.driver_ports;

import org.project4.core.domain.Book;

public interface BookService {
    Book getBook(Long id);
}