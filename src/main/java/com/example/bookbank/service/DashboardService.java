package com.example.bookbank.service;



import com.example.bookbank.repository.BookRepository;
import com.example.bookbank.repository.IssueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

    @Autowired
    private BookRepository bookRepo;

    @Autowired
    private IssueRepository issueRepo;

    public Map<String, Long> getStats() {

        long totalBooks = bookRepo.count();
        long issuedBooks = issueRepo.count();
        long availableBooks = totalBooks - issuedBooks;

        Map<String, Long> stats = new HashMap<>();
        stats.put("totalBooks", totalBooks);
        stats.put("issuedBooks", issuedBooks);
        stats.put("availableBooks", availableBooks);

        return stats;
    }
}
