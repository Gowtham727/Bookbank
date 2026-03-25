package com.example.bookbank.service;



import com.example.bookbank.entity.Book;
import com.example.bookbank.entity.Issue;
import com.example.bookbank.repository.BookRepository;
import com.example.bookbank.repository.IssueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class IssueService {

    @Autowired
    private IssueRepository issueRepo;

    @Autowired
    private BookRepository bookRepo;

    // 📥 Borrow Book
    public String borrowBook(Long userId, Long bookId,String username) {

        Book book = bookRepo.findById(bookId).orElse(null);

        if (book == null || book.getQuantity() <= 0) {
            return "Book Not Available";
        }

        // reduce quantity
        book.setQuantity(book.getQuantity() - 1);
        bookRepo.save(book);

        Issue issue = new Issue();
        issue.setId(userId);
        issue.setBookId(bookId);
        issue.setUsername(username);
        issue.setIssueDate(LocalDate.now());
        issue.setStatus("BORROWED");

        issueRepo.save(issue);

        return "Book Borrowed Successfully";
    }

    public List<Issue> readall() {
        return issueRepo.findAll();
    }


    public List<Issue> getUserIssues(Long userId) {
        return issueRepo.findByUserId(userId);
    }
    public List<Issue> getNotReturned() {
        return issueRepo.findByStatus("BORROWED");
    }
    public void returnBook(Long issueId) {

        Issue issue = issueRepo.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));

        // ✅ Update status
        issue.setStatus("RETURNED");
        issue.setReturnDate(LocalDate.now());

        // ✅ Increase book quantity
        Book book = bookRepo.findById(issue.getBookId()).get();
        book.setQuantity(book.getQuantity() + 1);

        bookRepo.save(book);
        issueRepo.save(issue);
    }
}