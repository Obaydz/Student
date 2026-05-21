package servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import services.DocumentService;
import services.StudentService;
import entities.Document;
import entities.DocumentCategory;

import java.util.List;

/**
 * Servlet implementation class AddDocument
 */
@WebServlet("/AddDocument")
public class AddDocument extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	private DocumentService ds;
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AddDocument() {
        super();
        ds = new DocumentService();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.getRequestDispatcher("DocumentForm.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Document d = new Document();
		d.setISBN(request.getParameter("ISBN"));
		d.setTitle(request.getParameter("title"));
		d.setCategory(DocumentCategory.valueOf(request.getParameter("Category")));
		d.setCopiesNbr(Integer.parseInt(request.getParameter("copiesNbr")));
		
		ds.addDocument(d);
		
		response.sendRedirect("DocumentServlet");
	}

}
