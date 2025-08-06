
<%@ page import="com.example.model.Batch" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    Batch batch = (Batch) request.getAttribute("batch");
    boolean editing = (batch != null);
%>
<html>
<head>
    <title>Add a Batch</title>
    <link rel="stylesheet" type="text/css" href="style1.css">
</head>
<body>
<div class="container">
    <h1><%=editing ? "Update" : "Add New"%> Batch</h1>
    <img src="images/zumba.png" alt="Zumba Image" height="300">
    <form action="batches" method="post">
        <input type="hidden" name="action" value="<%=editing ? "update" : "insert" %>"/>
            <% if (editing) { %>
        <input type="hidden" name="id" value="<%= batch.getId() %>"/>
            <% } %>
        <label for="name" >Name:</label>
        <input type="text" id="name" name="name"  value="<%=editing ? batch.getName() : "" %>" required />
        <label for="description" >Description:</label>
        <input type="text" id="description" name="description"  value="<%=editing ? batch.getDescription() : "" %>" required />
        <label for="time">Time:</label>
        <input type="text" id="time" name="time"  value="<%=editing ? batch.getTime() : "" %>" required />
        <button type="submit">Save</button>
        <p class="back-link"><a href="batches">← Back to list</a></p>

</body>
</html>
