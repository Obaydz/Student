<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Student List</title>
</head>
<body>
    <h2>List of Students</h2>
    <a href="AddStudent">Add New Student</a>
    <table border="1">
        <thead>
            <tr>
                <th>CIN</th>
                <th>Name</th>
                <th>Surname</th>
                <th>Group</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="student" items="${students}">
                <tr>
                    <td>${student.CIN}</td>
                    <td>${student.name}</td>
                    <td>${student.surname}</td>
                    <td>${student.groupName}</td>
                    <td>
                        <a href="EditStudentServlet?cin=${student.CIN}">Edit</a>
                        &nbsp;|&nbsp;
                        <a href="DeleteStudentServlet?cin=${student.CIN}"
                           onclick="return confirm('Delete student ${student.name} ${student.surname}?')">
                            Delete
                        </a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

</body>
</html>