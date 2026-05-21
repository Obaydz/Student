package servlets;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import entities.Student;
import services.StudentService;

@WebServlet("/AddStudent")
public class AddStudent extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private StudentService studentService;

    @Override
    public void init() throws ServletException {
        studentService = new StudentService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/StudentForm.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Student student = new Student();
        student.setCIN(request.getParameter("cin"));
        student.setName(request.getParameter("name"));
        student.setSurname(request.getParameter("surname"));
        student.setGroupName(request.getParameter("group"));

        studentService.addStudent(student);

        response.sendRedirect("StudentServlet");
    }
}
