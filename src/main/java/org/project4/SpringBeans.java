package org.project4;

import org.project4.core.driven_ports.BookRepository;
import org.project4.core.driver_ports.BookService;
import org.project4.core.driver_ports.BookServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringBeans {
    @Bean
    BookService bookService(final BookRepository bookRepository) {
        return new BookServiceImpl(bookRepository);

    }

}