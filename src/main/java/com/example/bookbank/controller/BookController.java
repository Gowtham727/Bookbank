package com.example.bookbank.controller;


import com.example.bookbank.entity.Book;
import com.example.bookbank.repository.BookRepository;
import com.example.bookbank.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class BookController {

    @Autowired
    BookRepository repo;
    @Autowired
    IssueService issueService;

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return repo.save(book);
    }

    @GetMapping
    public List<Book> getAll() {
        return repo.findAll();
    }

    @GetMapping("/search")
    public List<Book> search(@RequestParam String keyword) {
        return repo.findByTitleContaining(keyword);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
    @PostMapping("/return/{id}")
    public ResponseEntity<?> returnBook(@PathVariable Long id) {
        issueService.returnBook(id);
        return ResponseEntity.ok("Book Returned");
    }
}