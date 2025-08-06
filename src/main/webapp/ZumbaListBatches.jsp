<%@ page import="com.example.model.Batch" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Welcome to Zumba Sessions!</title>
    <link rel="stylesheet" type="text/css" href="style3.css">
</head>
<body>
<div class="container">
    <h1>Batches List</h1>
    <p><img src="images/zumba.png" alt="Zumba Image" height="100"></p>
    <a href="batches?action=add" class="add-button">Add New Batch</a>
    <a href="register?action=add" class="add-button">Add New Participant</a>
    <a href="register" class="add-button">View Participants</a>
    <div>
        <table>
            <tr>
                <th>Name</th>
                <th>Description</th>
                <th>Time</th>
                <th>Actions</th>
            </tr>
        <%
          List<Batch> batches =(List<Batch>) request.getAttribute("listBatches");
          if (batches != null) {
            for(Batch batch: batches) {
        %>
            <tr>
                <td><%=batch.getName() %></td>
                <td><%=batch.getDescription() %></td>
                <td><%=batch.getTime() %></td>
                <td class="action-links">
                    <a href="batches?action=edit&id=<%= batch.getId() %>">Edit</a> |
                    <a href="batches?action=delete&id=<%= batch.getId() %>" onclick="return confirm('Are you sure you want to delete this batch?')">Delete</a>
                </td>
            </tr>
            <%
                    }
                }
            %>
        </table>
    </div>
</div>

</body>
</html>
