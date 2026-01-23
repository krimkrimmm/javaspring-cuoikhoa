package com.demo.do_an.services;
import com.demo.do_an.entities.Book;
import java.util.List;

public interface BookService {
    List<Book> findAll();

    Book findById(Long id);

    Book save(Book book);

    void delete(Long id);
}