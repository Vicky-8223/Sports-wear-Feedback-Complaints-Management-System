package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;
    ProductController(ProductService service){
        this.service=service;
    }
    @PostMapping
    public ResponseEntity<Product> create(@RequestBody Product prd){
        Product saved=service.create(prd);
        if(saved==null){
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(){
        List<Product> prds=service.getAll();
        if(prds==null||prds.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(prds);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Product> getByProductId(@PathVariable int id){
        Product prd=service.getById(id);
        if(prd==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(prd);
    }
    @GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Product>> getByCategoryName(@PathVariable String categoryName){
        return ResponseEntity.ok(service.getByCategoryName(categoryName));

    }
    @GetMapping("/name/{productName}")
    public ResponseEntity<?> getByProductName(@PathVariable String productName){
        List<Product> result=service.getByProductName(productName);
        if(result==null||result.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No products found with name: "+productName);
        }
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable int id,@RequestBody Product prd){
        Product updated=service.update(id,prd);
        return (updated==null)?ResponseEntity.badRequest().build():ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteProductById(@PathVariable int id){
        return ResponseEntity.ok(service.deleteById(id));
    }
}
