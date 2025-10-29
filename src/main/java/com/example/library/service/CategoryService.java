package com.example.library.service;

import com.example.library.exception.BusinessException;
import com.example.library.exception.NotFoundException;
import com.example.library.model.dto.category.CategoryRequest;
import com.example.library.model.entity.Category;
import com.example.library.repository.BookRepository;
import com.example.library.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service @RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final BookRepository bookRepository;

    public List<Category> findAll(){ return categoryRepository.findAll(); }

    public Category create(CategoryRequest req){
        Category c = Category.builder().name(req.getName()).build();
        return categoryRepository.save(c);
    }

    public Category get(Long id){
        return categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Kategori bulunamadı: " + id));
    }

    @Transactional
    public String delete(Long id){
        Category c = get(id);
        long count = bookRepository.countByCategoryId(id);
        if(count > 0){
            throw new BusinessException("Bu kategoriye ait kitap var. Bu kategori silinemedi.");
        }
        categoryRepository.delete(c);
        return "Kategori silindi.";
    }
}
