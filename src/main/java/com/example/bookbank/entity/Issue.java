package com.example.bookbank.entity;



import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "issues")
@Getter

@Setter
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long bookId;
private String username;
    private LocalDate issueDate;
    private LocalDate returnDate;

    private String status; // BORROWED / RETURNED

    // Constructors
    public Issue() {}

    public Issue(Long userId, Long bookId,String username, LocalDate issueDate, String status) {
        this.userId = userId;
        this.bookId = bookId;
        this.username=username;
        this.issueDate = issueDate;
        this.status = status;
    }


}