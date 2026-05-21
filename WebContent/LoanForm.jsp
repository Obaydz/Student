<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="entities.Student" %>
<%@ page import="entities.Document" %>
<html>
<head>
    <title>Loan Form</title>
</head>
<body>

    <h2>Add a New Loan</h2>

    <form action="AddLoanServlet" method="post">
        <table>
            <tr>
                <td>Student:</td>
                <td>
                    <select name="studentCin" required>
                        <option value="">-- Select Student --</option>
                        <%
                            List<Student> students = (List<Student>) request.getAttribute("students");
                            if (students != null) {
                                for (Student s : students) {
                        %>
                                    <option value="<%= s.getCIN() %>"><%= s.getName() %> <%= s.getSurname() %> (<%= s.getCIN() %>)</option>
                        <%
                                }
                            }
                        %>
                    </select>
                </td>
            </tr>
            <tr>
                <td>Document:</td>
                <td>
                    <select name="documentIsbn" required>
                        <option value="">-- Select Document --</option>
                        <%
                            List<Document> docs = (List<Document>) request.getAttribute("documents");
                            if (docs != null) {
                                for (Document doc : docs) {
                        %>
                                    <option value="<%= doc.getISBN() %>"><%= doc.getTitle() %> (<%= doc.getISBN() %>)</option>
                        <%
                                }
                            }
                        %>
                    </select>
                </td>
            </tr>
            <tr>
                <td>Start Date:</td>
                <td>
                    <input type="date" name="startDate" required />
                </td>
            </tr>
            <tr>
                <td>End Date:</td>
                <td>
                    <input type="date" name="endDate" required />
                </td>
            </tr>
            <tr>
                <td colspan="2">
                    <input type="submit" value="Add Loan" />
                </td>
            </tr>
        </table>
    </form>

    <br>
    <a href="LoanServlet">View all loans</a>

</body>
</html>
