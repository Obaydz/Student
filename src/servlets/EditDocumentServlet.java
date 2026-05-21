package servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import entities.Document;
import entities.DocumentCategory;
import dao.documentDAO;

@WebServlet("/EditDocumentServlet")
public class EditDocumentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public EditDocumentServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String isbn = request.getParameter("isbn");
		Document doc = documentDAO.findByISBN(isbn);
		request.setAttribute("document", doc);
		request.getRequestDispatcher("DocumentForm.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String isbn = request.getParameter("ISBN");
		String title = request.getParameter("title");
		DocumentCategory category = DocumentCategory.valueOf(request.getParameter("Category"));
		int copiesNbr = Integer.parseInt(request.getParameter("copiesNbr"));
		
		Document d = new Document();
		d.setISBN(isbn);
		d.setTitle(title);
		d.setCategory(category);
		d.setCopiesNbr(copiesNbr);
		
		documentDAO.update(d);
		
		response.sendRedirect("DocumentServlet");
	}

}
