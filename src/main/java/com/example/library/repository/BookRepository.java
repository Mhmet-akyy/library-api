package com.example.library.repository;
import com.example.library.model.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BookRepository extends JpaRepository<Book, Long> {
    long countByCategoryId(Long categoryId);
}
