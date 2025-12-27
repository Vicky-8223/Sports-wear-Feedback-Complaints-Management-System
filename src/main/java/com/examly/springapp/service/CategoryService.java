package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.examly.springapp.model.Category;

public interface CategoryService{
    Category create(Category category);
    Category update(int id,Category category);
    List<Category> getAll();
    Page<Category> getAllPages(Pageable pageable);
    Category getById(int id);
    boolean deleteById(int id);
    
}
