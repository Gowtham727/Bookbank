package com.example.bookbank.repository;



import com.example.bookbank.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // 🔍 Search
    List<Book> findByTitleContaining(String keyword);
}