package com.demo.do_an.services.impl;
import org.springframework.stereotype.Service;
import com.demo.do_an.entities.Book;
import com.demo.do_an.repository.BookRepository;
import com.demo.do_an.services.BookService;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository repo;

    public BookServiceImpl(BookRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Book> findAll() {
        return repo.findAll();
    }

    @Override
    public Book findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Book save(Book book) {
        return repo.save(book);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}