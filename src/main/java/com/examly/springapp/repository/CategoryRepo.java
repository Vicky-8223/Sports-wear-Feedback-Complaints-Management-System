package com.examly.springapp.repository;


import com.examly.springapp.model.Category;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public interface CategoryRepo extends JpaRepository<Category,Integer>{
    List<Category> findByCategoryName(String name);
    // @PersistenceContext
    // private EntityManager em;
    
    // public Category save(Category cat){
    //     if(cat.getCategoryId()==0){
    //         em.persist(cat);
    //         return cat;
    //     }else{
    //         return em.merge(cat);
    //     }
    // }
    // public Category findById(int id){
    //     return em.find(Category.class,id);
    // }
    // public List<Category> findAll(){
    //     return em.createQuery("Select c from Category c",Category.class).getResultList();
    // }
    // public void deleteById(int id){
    //     Category cat=em.find(Category.class,id);
    //     if(cat!=null){
    //         em.remove(cat);
    //     }
    // }
    // public boolean existsById(int id){
    //     Long count=em.createQuery(
    //         "Select COUNT(c) from Category c where c.categoryId= :id",Long.class).setParameter("id",id).getSingleResult();
    //         return count>0;
    // }
}
