package servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import entities.Loan;
import entities.Student;
import entities.Document;
import services.StudentService;
import services.DocumentService;
import services.LoanService;
import dao.studentDAO;
import dao.documentDAO;

@WebServlet("/AddLoanServlet")
public class AddLoanServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private StudentService studentService;
	private DocumentService documentService;
	private LoanService loanService;
       
    public AddLoanServlet() {
        super();
        studentService = new StudentService();
        documentService = new DocumentService();
        loanService = new LoanService();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<Student> students = studentService.getAllStudents();
		List<Document> documents = documentService.getAllDocuments();
		
		request.setAttribute("students", students);
		request.setAttribute("documents", documents);
		
		request.getRequestDispatcher("LoanForm.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String cin = request.getParameter("studentCin");
		String isbn = request.getParameter("documentIsbn");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		
		Student student = studentDAO.findByCIN(cin);
		Document document = documentDAO.findByISBN(isbn);
		
		if (student != null && document != null) {
			Loan loan = new Loan();
			loan.setStudent(student);
			loan.setDocument(document);
			loan.setStartDate(startDate);
			loan.setEndDate(endDate);
			
			loanService.addLoan(loan);
		}
		
		response.sendRedirect("LoanServlet");
	}

}
