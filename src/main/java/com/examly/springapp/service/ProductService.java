package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;

@Service
public  interface ProductService {
    Product create(Product prd);
    List<Product> getAll();
    Product update(int id,Product prd);
    Product getById(int id);
    boolean deleteById(int id);
    List<Product> getByCategoryName(String name);
    List<Product> getByProductName(String name);
    
    
}
