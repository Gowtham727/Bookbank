package com.example.bookbank.repository;


import com.example.bookbank.entity.Issue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface IssueRepository extends JpaRepository<Issue, Long> {


    List<Issue> findByUserId(Long userId);
    List<Issue> findAll();


    List<Issue> findByStatus(String borrowed);
}