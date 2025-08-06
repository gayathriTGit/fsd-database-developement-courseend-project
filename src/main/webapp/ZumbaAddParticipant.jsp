<%@ page import="com.example.model.Participant" %>
<%@ page import="com.example.model.Batch" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    Participant participant   = (Participant) request.getAttribute("participant");
    List<Batch> batches = (List<Batch>) request.getAttribute("allBatches");
    boolean editing = (participant != null);
%>
<html>
<head>
    <title>Add a Participant</title>
    <link rel="stylesheet" type="text/css" href="style1.css">
</head>
<body>
    <div class="container">
        <h1><%=editing ? "Update" : "Add New" %> Participant</h1>
        <img src="images/zumba.png" alt="Zumba Image" height="300">
        <form action="register" method="post">
            <input type="hidden" name="action" value="<%=editing ? "update" : "insert" %>"/>
            <% if (editing) { %>
            <input type="hidden" name="id" value="<%= participant.getId() %>"/>
            <% } %>
            <label for="fullname" >Full Name:</label>
            <input type="text" id="fullname" name="fullname"  value="<%=editing ? participant.getFullName() : "" %>" required />
            <label for="address">Address:</label>
            <input type="text" id="address" name="address"  value="<%=editing ? participant.getAddress() : "" %>" required />
            <label for="cityState">City, State:</label>
            <input type="text" id="cityState" name="cityState" value="<%=editing ? participant.getCityState() : "" %>" required />
            <label for="email">Email:</label>
            <input type="text" id="email" name="email" value="<%=editing ? participant.getEmail() : "" %>" required />
            <label for="phone">Phone:</label>
            <input type="text" id="phone" name="phone" value="<%=editing ? participant.getPhone() : "" %>" required />
            <label for="batch">Batch:</label>
            <select id="batch" name="batch" class="form-select">
                <option value="">-- Select Category --</option>
                <% if (batches != null) {
                    for (Batch batch : batches) { %>
                <option value="<%= batch.getId() %>"
                        <%= (editing && participant.getBatchId() != 0 && participant.getBatchId()== batch.getId()) ? "selected" : "" %>>
                    <%= batch.getName() + " " + batch.getTime()%>
                </option>
                <% }
                } %>
            </select><br>
            <button type="submit">Save</button>
            <p class="back-link"><a href="register">← Back to list</a></p>
        </form>
    </div>
</body>
</html>
