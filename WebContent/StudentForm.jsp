<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="entities.Student" %>
<html>
<head>
    <title><%= "Student" %></title>
</head>
<body>

<%
    Student student = (Student) request.getAttribute("student");
    boolean isEdit = (student != null);
    String action = isEdit ? "EditStudentServlet" : "AddStudent";
%>

    <h2><%= isEdit ? "Edit Student" : "Add a New Student" %></h2>

    <form action="<%= action %>" method="post">
        <table>
            <tr>
                <td>CIN:</td>
                <td>
                    <% if (isEdit) { %>
                        <%-- CIN is the PK, don't let the user change it --%>
                        <%= student.getCIN() %>
                        <input type="hidden" name="cin" value="<%= student.getCIN() %>" />
                    <% } else { %>
                        <input type="text" name="cin" required />
                    <% } %>
                </td>
            </tr>
            <tr>
                <td>Name:</td>
                <td>
                    <input type="text" name="name" required
                           value="<%= isEdit ? student.getName() : "" %>" />
                </td>
            </tr>
            <tr>
                <td>Surname:</td>
                <td>
                    <input type="text" name="surname" required
                           value="<%= isEdit ? student.getSurname() : "" %>" />
                </td>
            </tr>
            <tr>
                <td>Group:</td>
                <td>
                    <select name="group">
                        <option value="G1" <%= (isEdit && "G1".equals(student.getGroupName())) ? "selected" : "" %>>G1</option>
                        <option value="G2" <%= (isEdit && "G2".equals(student.getGroupName())) ? "selected" : "" %>>G2</option>
                    </select>
                </td>
            </tr>
            <tr>
                <td colspan="2">
                    <input type="submit" value="<%= isEdit ? "Update Student" : "Add Student" %>" />
                </td>
            </tr>
        </table>
    </form>

    <br>
    <a href="StudentServlet">View all students</a>

</body>
</html>