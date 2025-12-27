package com.examly.springapp.service;

import com.examly.springapp.repository.CategoryRepo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.examly.springapp.model.Category;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepo repo;
    CategoryServiceImpl(CategoryRepo repo){
        this.repo=repo;
    }
    @Override
    public Category create(Category cat){
        if(cat==null||cat.getCategoryName()==null||cat.getCategoryName().trim().isEmpty())return null;
        return repo.save(cat);
    }
    @Override
    public Category update(int id,Category cat){
        Category existing=repo.findById(id).orElse(null);
        if(existing==null)return null;
        existing.setCategoryName(cat.getCategoryName());
        return repo.save(existing);
    }    
    @Override
    public List<Category> getAll(){
        return repo.findAll();
    }
    @Override
    public Category getById(int id){
        return repo.findById(id).orElse(null);
    }
    @Override 
    public boolean deleteById(int id){
        if(repo.existsById(id)){
            repo.deleteById(id);
            return true;
        }
        return false;
    }
    @Override
    public Page<Category> getAllPages(Pageable page){
        return repo.findAll(page);
    }
}
