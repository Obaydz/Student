package dao;

import entities.Document;
import javax.persistence.*;
import java.util.List;

public class documentDAO {

    private static final EntityManagerFactory EMF =
            Persistence.createEntityManagerFactory("libraryPU");

    public static void save(Document document) {
        EntityManager em = EMF.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(document);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public static Document findByISBN(String isbn) {
        EntityManager em = EMF.createEntityManager();
        try {
            return em.find(Document.class, isbn);   
        } finally {
            em.close();
        }
    }

    public static List<Document> findAll() {
        EntityManager em = EMF.createEntityManager();
        try {
            return em.createQuery("SELECT d FROM Document d", Document.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    public static void update(Document document) {
        EntityManager em = EMF.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(document);     
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public static void deleteByISBN(String isbn) {
        EntityManager em = EMF.createEntityManager();
        try {
            em.getTransaction().begin();
            Document document = em.find(Document.class, isbn);
            if (document != null) {
                em.remove(document);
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
