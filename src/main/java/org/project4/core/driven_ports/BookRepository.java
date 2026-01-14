package org.project4.core.driven_ports;

import org.project4.core.domain.Book;

public interface BookRepository {

    Book findById(Long id);
}
