<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Loan List</title>
</head>
<body>
    <h2>List of Loans</h2>
    <a href="AddLoanServlet">Add New Loan</a>
    <table border="1">
        <thead>
            <tr>
                <th>Loan ID</th>
                <th>Student</th>
                <th>Document</th>
                <th>Start Date</th>
                <th>End Date</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="loan" items="${loans}">
                <tr>
                    <td>${loan.id}</td>
                    <td>${loan.student.name} ${loan.student.surname} (${loan.student.CIN})</td>
                    <td>${loan.document.title} (${loan.document.ISBN})</td>
                    <td>${loan.startDate}</td>
                    <td>${loan.endDate}</td>
                    <td>
                        <a href="DeleteLoanServlet?id=${loan.id}"
                           onclick="return confirm('Delete loan ${loan.id}?')">
                            Delete
                        </a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

</body>
</html>
