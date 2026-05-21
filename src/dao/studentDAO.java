package dao;

import entities.Student;
import javax.persistence.*;
import java.util.List;

public class studentDAO {

    private static final EntityManagerFactory EMF =
            Persistence.createEntityManagerFactory("libraryPU");

    public static void save(Student student) {
        EntityManager em = EMF.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(student);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public static Student findByCIN(String cin) {
        EntityManager em = EMF.createEntityManager();
        try {
            return em.find(Student.class, cin);   
        } finally {
            em.close();
        }
    }

    public static List<Student> findAll() {
        EntityManager em = EMF.createEntityManager();
        try {
            return em.createQuery("SELECT s FROM Student s", Student.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    public static void update(Student student) {
        EntityManager em = EMF.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(student);     
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public static void deleteByCIN(String cin) {
        EntityManager em = EMF.createEntityManager();
        try {
            em.getTransaction().begin();
            Student student = em.find(Student.class, cin);
            if (student != null) {
                em.remove(student);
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
