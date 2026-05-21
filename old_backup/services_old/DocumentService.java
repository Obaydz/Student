package services;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.List;
import entities.Document;

public class DocumentService {
	private EntityManagerFactory emf;
	
	public DocumentService() {
		this.emf = Persistence.createEntityManagerFactory("libraryPU");
	}
	
	public void addDocument(Document d) {
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		em.persist(d);
		em.getTransaction().commit();
		em.close();
	}
	
	public List<Document> getAllDocuments() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery("SELECT d FROM Document d", Document.class).getResultList();
		} finally {
			em.close();
		}
	}
}
