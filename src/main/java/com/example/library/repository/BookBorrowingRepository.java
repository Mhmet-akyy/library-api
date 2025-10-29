package com.example.library.repository;
import com.example.library.model.entity.BookBorrowing;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BookBorrowingRepository extends JpaRepository<BookBorrowing, Long> {}
