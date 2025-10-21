package services;

import entities.Salle;

import javax.persistence.*;
import java.util.List;

public class SalleService {

    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("default");
    private EntityManager em;

    public SalleService() {
        em = emf.createEntityManager();
    }

    // CREATE
    public void create(Salle salle) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(salle);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        }
    }

    // READ (by ID)
    public Salle findById(int id) {
        return em.find(Salle.class, id);
    }

    // READ ALL
    public List<Salle> findAll() {
        TypedQuery<Salle> query = em.createQuery("SELECT s FROM Salle s", Salle.class);
        return query.getResultList();
    }

    // UPDATE
    public boolean update(Salle salle) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(salle);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    // DELETE
    public boolean delete(Salle salle) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            salle = em.merge(salle);
            em.remove(salle);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }
}
