<jsp:include page="includes/header.jsp" />

<div class="card">
<%@ page import="java.util.List" %>
<%@ page import="com.college.model.Faculty" %>

<h2>Faculty List</h2>

<table border="1">
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
    <th>Department</th>
    <th>Action</th>
</tr>

<%
List<Faculty> list =
    (List<Faculty>) request.getAttribute("facultyList");

if (list != null) {
for (Faculty f : list) {
%>
<tr>
    <td><%= f.getFId() %></td>
    <td><%= f.getName() %></td>
    <td><%= f.getEmail() %></td>
    <td><%= f.getDeptName() %></td>
    <td>
        <a href="deleteFaculty?id=<%= f.getFId() %>">Delete</a>
    </td>
</tr>
<% }
} %>
</table>

<br>
<a href="adminDashboard.jsp">Back</a>
</div>

<%
    String msg = (String) request.getAttribute("msg");
    String msgType = (String) request.getAttribute("msgType");
    if (msg != null && !msg.isEmpty()) {
%>
<div class="toast-notification toast-<%= msgType %>" id="toastMsg">
    <i class="fas <%= "success".equals(msgType) ? "fa-check-circle" : "fa-exclamation-circle" %>"></i>
    <span><%= msg %></span>
    <button class="toast-close" onclick="document.getElementById('toastMsg').remove()">&times;</button>
</div>
<script>
    setTimeout(function() {
        var toast = document.getElementById('toastMsg');
        if (toast) toast.remove();
    }, 4000);
</script>
<% } %>

<jsp:include page="includes/footer.jsp" />
