package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService{
    private final ProductRepo repo;
    public ProductServiceImpl(ProductRepo repo){
        this.repo=repo;
    }
    @Override
    public Product create(Product prd){
        if(prd==null||prd.getProductName()==null||prd.getCategory()==null)return null;
        return repo.save(prd);
    }
    @Override
    public List<Product> getAll(){
        return repo.findAll();
    }
    @Override
    public Product getById(int id){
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
    public Product update(int id,Product prd){
         Product existing=repo.findById(id).orElse(null);
         if(existing==null)return null;
         existing.setProductName(prd.getProductName());
         existing.setPrice(prd.getPrice());
         existing.setCategory(prd.getCategory());
         return repo.save(existing);
    }
    @Override
    public List<Product> getByCategoryName(String name){
        return repo.findByCategoryCategoryName(name);
    }
    @Override
    public List<Product> getByProductName(String name){
        return repo.findByProductName(name);
        
    }
}
