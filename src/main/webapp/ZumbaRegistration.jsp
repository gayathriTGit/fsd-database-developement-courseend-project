<%@ page import="com.example.model.Participant" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Welcome to Zumba Sessions!</title>
    <link rel="stylesheet" type="text/css" href="style3.css">
</head>
<body>
  <div class="container">
    <h1>Participants List</h1>
    <p><img src="images/zumba.png" alt="Zumba Image" height="100"></p>
    <a href="register?action=add" class="add-button">Add New Participant</a>
    <a href="batches?action=add" class="add-button">Add New Batch</a>
    <a href="batches" class="add-button">View Batches</a>
    <div>
      <table>
        <tr>
          <th>Full Name</th>
          <th>Email</th>
          <th>Batch Info</th>
          <th>Actions</th>
        </tr>
        <%
          List<Participant> participants =(List<Participant>) request.getAttribute("listParticipants");
          if (participants != null) {
            for(Participant participant: participants) {
        %>
          <tr>
            <td><%=participant.getFullName() %></td>
            <td><%=participant.getEmail() %></td>
            <td>
              <% if (participant.getBatchInfo() != null) { %>
                  <span class="category-tag"><%= participant.getBatchInfo() %></span>
              <% }
                 else { %>
                  <span class="category-tag">No batch</span>
              <%
              }
              %>
            </td>
            <td class="action-links">
              <a href="register?action=edit&id=<%= participant.getId() %>">Edit</a> |
              <a href="register?action=delete&id=<%= participant.getId() %>" onclick="return confirm('Are you sure you want to delete this participant?')">Delete</a>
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
