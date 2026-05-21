<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Document List</title>
</head>
<body>
    <h2>List of Documents</h2>
    <a href="AddDocument">Add New Document</a>
    <table border="1">
        <thead>
            <tr>
                <th>ISBN</th>
                <th>Title</th>
                <th>Copies Number</th>
                <th>Category</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="document" items="${documents}">
                <tr>
                    <td>${document.ISBN}</td>
                    <td>${document.title}</td>
                    <td>${document.copiesNbr}</td>
                    <td>${document.category}</td>
                    <td>
                        <a href="EditDocumentServlet?isbn=${document.ISBN}">Edit</a>
                        &nbsp;|&nbsp;
                        <a href="DeleteDocumentServlet?isbn=${document.ISBN}"
                           onclick="return confirm('Delete document ${document.title}?')">
                            Delete
                        </a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

</body>
</html>
