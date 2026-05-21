package servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import dao.loanDAO;

@WebServlet("/DeleteLoanServlet")
public class DeleteLoanServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public DeleteLoanServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String idStr = request.getParameter("id");
		if (idStr != null && !idStr.trim().isEmpty()) {
			try {
				Long id = Long.parseLong(idStr);
				loanDAO.deleteById(id);
			} catch (NumberFormatException e) {
			}
		}
		response.sendRedirect("LoanServlet");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
