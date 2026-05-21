package services;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.List;
import entities.Loan;

public class LoanService {
	private EntityManagerFactory emf;
	
	public LoanService() {
		this.emf = Persistence.createEntityManagerFactory("libraryPU");
	}
	
	public void addLoan(Loan loan) {
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		em.persist(loan);
		em.getTransaction().commit();
		em.close();
	}
	
	public List<Loan> getAllLoans() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery("SELECT l FROM Loan l", Loan.class).getResultList();
		} finally {
			em.close();
		}
	}
}
