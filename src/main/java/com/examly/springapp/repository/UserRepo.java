package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public interface UserRepo extends JpaRepository<User,Long> {

     List<User> findByRole(String role);
     List<User> findByUsernameAndRole(String username,String role);
    
    // @PersistenceContext
    // private EntityManager em;

    // public User save(User user) {
    //     if (user.getUserId() == 0){
    //         em.persist(user);
    //         return user;
    //     } else {
    //         return em.merge(user);
    //     }
    // }

    // public User findById(Long id) {
    //     return em.find(User.class, id);
    // }

    // public List<User> findAll() {
    //     return em.createQuery("SELECT u FROM User u", User.class)
    //              .getResultList();
    // }

    // public void deleteById(Long id) {
    //     User user = em.find(User.class, id);
    //     if (user != null) {
    //         em.remove(user);
    //     }
    // }

    // public boolean existsById(Long id) {
    //     Long count = em.createQuery(
    //             "SELECT COUNT(u) FROM User u WHERE u.userId = :id",
    //             Long.class)
    //             .setParameter("id", id)
    //             .getSingleResult();
    //     return count > 0;
    // }
}
