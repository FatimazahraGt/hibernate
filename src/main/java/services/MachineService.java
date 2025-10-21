package services;

import entities.Machine;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

public class MachineService {

    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("default");
    private EntityManager em;

    public MachineService() {
        em = emf.createEntityManager();
    }

    // CREATE
    public void create(Machine machine) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(machine);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        }
    }

    // READ (by ID)
    public Machine findById(int id) {
        return em.find(Machine.class, id);
    }

    // READ ALL
    public List<Machine> findAll() {
        TypedQuery<Machine> query = em.createQuery("SELECT m FROM Machine m", Machine.class);
        return query.getResultList();
    }

    // UPDATE
    public boolean update(Machine machine) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(machine);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    // DELETE
    public boolean delete(Machine machine) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            machine = em.merge(machine);
            em.remove(machine);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    // FIND BETWEEN DATES (Named Query)
    public List<Machine> findBetweenDate(Date d1, Date d2) {
        TypedQuery<Machine> query = em.createNamedQuery("Machine.findBetweenDate", Machine.class);
        query.setParameter("d1", d1);
        query.setParameter("d2", d2);
        return query.getResultList();
    }
}
