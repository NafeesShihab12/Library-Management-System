package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.repository.BookRepository;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;


@Service
public class BookService {


    private final BookRepository repository;


    public BookService(BookRepository repository) {
        this.repository = repository;
    }


    public Book save(Book book) { return repository.save(book); }
    public List<Book> findAll() { return repository.findAll(); }
    public Optional<Book> findById(Long id) { return repository.findById(id); }
    public void deleteById(Long id) { repository.deleteById(id); }
    public List<Book> findByAuthor(String author) { return repository.findByAuthorContainingIgnoreCase(author); }
    public List<Book> findByGenre(String genre) { return repository.findByGenreIgnoreCase(genre); }
    public List<Book> findByPublication(String publication) { return repository.findByPublicationContainingIgnoreCase(publication); }
}