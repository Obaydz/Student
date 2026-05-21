package dao;

import entities.Loan;
import javax.persistence.*;
import java.util.List;

public class loanDAO {

    private static final EntityManagerFactory EMF =
            Persistence.createEntityManagerFactory("libraryPU");

    public static void save(Loan loan) {
        EntityManager em = EMF.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(loan);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public static Loan findById(Long id) {
        EntityManager em = EMF.createEntityManager();
        try {
            return em.find(Loan.class, id);   
        } finally {
            em.close();
        }
    }

    public static List<Loan> findAll() {
        EntityManager em = EMF.createEntityManager();
        try {
            return em.createQuery("SELECT l FROM Loan l", Loan.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    public static void update(Loan loan) {
        EntityManager em = EMF.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(loan);     
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public static void deleteById(Long id) {
        EntityManager em = EMF.createEntityManager();
        try {
            em.getTransaction().begin();
            Loan loan = em.find(Loan.class, id);
            if (loan != null) {
                em.remove(loan);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
