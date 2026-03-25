package com.example.bookbank.controller;



import com.example.bookbank.entity.*;
import com.example.bookbank.repository.*;
import com.example.bookbank.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping("/api/issues")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class IssueController {

    @Autowired
    IssueService issueService;


    @Autowired
    BookRepository bookRepo;
    @Autowired
    IssueRepository issueRepo;

    @PostMapping("/borrow")
    public String borrow(@RequestBody Map<String, Long> req) {

        Long userId = req.get("userId");
        Long bookId = req.get("bookId");

        Book book = bookRepo.findById(bookId).orElse(null);

        if (book == null || book.getQuantity() <= 0) {
            return "Not Available";
        }

        book.setQuantity(book.getQuantity() - 1);
        bookRepo.save(book);

        Issue issue = new Issue();
        issue.setUserId(userId);
        issue.setBookId(bookId);
        issue.setIssueDate(LocalDate.now());
        issue.setStatus("BORROWED");

        issueRepo.save(issue);

        return "Book Borrowed";
    }
    @GetMapping
    public List<Issue> getAll() {
        return issueService.readall();
    }
    @GetMapping("/user/{userId}")
    public List<Issue> getUserIssues(@PathVariable Long userId) {
        return issueService.getUserIssues(userId);
    }
    @GetMapping("/not-returned")
    public List<Issue> getNotReturned() {
        return issueService.getNotReturned();
    }
    @PostMapping("/return/{id}")
    public ResponseEntity<?> returnBook(@PathVariable Long id) {
        issueService.returnBook(id);
        return ResponseEntity.ok("Book Returned");
    }
}