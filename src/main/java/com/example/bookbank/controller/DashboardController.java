package com.example.bookbank.controller;



import com.example.bookbank.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class DashboardController {

    @Autowired
    BookRepository bookRepo;

    @Autowired
    IssueRepository issueRepo;

    @GetMapping
    public Map<String, Long> getStats() {

        long total = bookRepo.count();

        long issued = issueRepo.count();

        Map<String, Long> map = new HashMap<>();
        map.put("totalBooks", total);
        map.put("issuedBooks", issued);
        map.put("availableBooks", total - issued);

        return map;
    }
}
