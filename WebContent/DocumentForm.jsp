<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="entities.Document" %>
<%@ page import="entities.DocumentCategory" %>
<html>
<head>
    <title><%= "Document" %></title>
</head>
<body>

<%
    Document d = (Document) request.getAttribute("document");
    boolean isEdit = (d != null);
    String action = isEdit ? "EditDocumentServlet" : "AddDocument";
%>

    <h2><%= isEdit ? "Edit Document" : "Add a New Document" %></h2>

    <form action="<%= action %>" method="post">
        <table>
            <tr>
                <td>ISBN:</td>
                <td>
                    <% if (isEdit) { %>
                        <%= d.getISBN() %>
                        <input type="hidden" name="ISBN" value="<%= d.getISBN() %>" />
                    <% } else { %>
                        <input type="text" name="ISBN" required />
                    <% } %>
                </td>
            </tr>
            <tr>
                <td>Title:</td>
                <td>
                    <input type="text" name="title" required
                           value="<%= isEdit ? d.getTitle() : "" %>" />
                </td>
            </tr>
            <tr>
                <td>Copies Number:</td>
                <td>
                    <input type="number" name="copiesNbr" required
                           value="<%= isEdit ? d.getCopiesNbr() : "" %>" />
                </td>
            </tr>
            <tr>
                <td>Category:</td>
                <td>
                    <select name="Category">
                        <option value="BOOK" <%= (isEdit && DocumentCategory.BOOK.equals(d.getCategory())) ? "selected" : "" %>>BOOK</option>
                        <option value="MAGAZINE" <%= (isEdit && DocumentCategory.MAGAZINE.equals(d.getCategory())) ? "selected" : "" %>>MAGAZINE</option>
                        <option value="END_OF_STUDY_REPORT" <%= (isEdit && DocumentCategory.END_OF_STUDY_REPORT.equals(d.getCategory())) ? "selected" : "" %>>END_OF_STUDY_REPORT</option>
                        <option value="INTERNSHIP_REPORT" <%= (isEdit && DocumentCategory.INTERNSHIP_REPORT.equals(d.getCategory())) ? "selected" : "" %>>INTERNSHIP_REPORT</option>
                    </select>
                </td>
            </tr>
            <tr>
                <td colspan="2">
                    <input type="submit" value="<%= isEdit ? "Update Document" : "Add Document" %>" />
                </td>
            </tr>
        </table>
    </form>

    <br>
    <a href="DocumentServlet">View all documents</a>

</body>
</html>
