package com.examly.springapp.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Feedback;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class FeedbackRepo {

    @PersistenceContext
    private EntityManager em;

    public Feedback save(Feedback feedback) {
        if (feedback.getFeedbackId() == 0){
            em.persist(feedback);
            return feedback;
        } else {
            return em.merge(feedback);
        }
    }

    public Feedback findById(Long id) {
        return em.find(Feedback.class, id);
    }

    public List<Feedback> findAll() {
        return em.createQuery("SELECT f FROM Feedback f", Feedback.class)
                 .getResultList();
    }

    public void deleteById(Long id) {
        Feedback feedback = em.find(Feedback.class, id);
        if (feedback != null) {
            em.remove(feedback);
        }
    }

    public boolean existsById(Long id) {
        Long count = em.createQuery(
                "SELECT COUNT(f) FROM Feedback f WHERE f.feedbackId = :id",
                Long.class)
                .setParameter("id", id)
                .getSingleResult();
        return count > 0;
    }
}
