package com.examly.springapp.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Rating;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class RatingRepo {

    @PersistenceContext
    private EntityManager em;

    public Rating save(Rating rating) {
        if (rating.getRatingId() == 0 ) {
            em.persist(rating);
            return rating;
        } else {
            return em.merge(rating);
        }
    }

    public Rating findById(Long id) {
        return em.find(Rating.class, id);
    }

    public List<Rating> findAll() {
        return em.createQuery("SELECT r FROM Rating r", Rating.class)
                 .getResultList();
    }

    public void deleteById(Long id) {
        Rating rating = em.find(Rating.class, id);
        if (rating != null) {
            em.remove(rating);
        }
    }

    public boolean existsById(Long id) {
        Long count = em.createQuery(
                "SELECT COUNT(r) FROM Rating r WHERE r.ratingId = :id",
                Long.class)
                .setParameter("id", id)
                .getSingleResult();
        return count > 0;
    }
}
