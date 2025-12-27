package com.examly.springapp.repository;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public interface ProductRepo extends JpaRepository<Product,Integer>{
    List<Product> findByCategoryCategoryName(String categoryName);
    List<Product> findByProductName(String productName);
    // @PersistenceContext
    // private EntityManager em;

    // public Product save(Product prd){
    //     if(prd.getProductId()==0){
    //         em.persist(prd);
    //         return prd;
    //     }
    //     else{
    //         return em.merge(prd);
    //     }
    // }
    // public Product findById(int id){
    //     return em.find(Product.class,id);
    // }
    // public List<Product> findAll(){
    //     return em.createQuery("Select p from Product p",Product.class).getResultList();
    // }
    // public void deleteById(int id){
    //     Product eprd=em.find(Product.class,id);
    //     if(eprd!=null){
    //         em.remove(eprd);
    //     }
    // }
    // public boolean existsById(int id){
    //     Long count=em.createQuery("select COUNT(p) from Product p where p.productId=id",Long.class).setParameter("id",id).getSingleResult();
    //     return count>0;
    // }
}
