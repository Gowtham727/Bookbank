package com.example.bookbank.service;



import com.example.bookbank.entity.Book;
import com.example.bookbank.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepo;

    public Book addBook(Book book) {
        return bookRepo.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    public void deleteBook(Long id) {
        bookRepo.deleteById(id);
    }

    public List<Book> searchBooks(String keyword) {
        return bookRepo.findByTitleContaining(keyword);
    }

    public Book getBookById(Long id) {
        return bookRepo.findById(id).orElse(null);
    }

    public Book updateBook(Book book) {
        return bookRepo.save(book);
    }
}
