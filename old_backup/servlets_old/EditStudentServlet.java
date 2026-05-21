package servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import entities.Student;
import dao.studentDAO;

@WebServlet("/EditStudentServlet")
public class EditStudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public EditStudentServlet() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String cin = request.getParameter("cin");
		
		Student st = studentDAO.findByCIN(cin);
		
		request.setAttribute("student", st);
		
		request.getRequestDispatcher("StudentForm.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String cin = request.getParameter("cin");
		String name = request.getParameter("name");
		String surname = request.getParameter("surname");
		String group = request.getParameter("group");
		
		Student s = new Student(cin,name,surname,group);
		
		studentDAO.update(s);
		
		response.sendRedirect("StudentServlet");
	}

}
