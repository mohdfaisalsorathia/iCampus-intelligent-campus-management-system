<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.college.model.Student" %>
<jsp:include page="includes/header.jsp" />

<div class="card">
<h2>Student List</h2>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Department</th>
        <th>Division</th>
        <th>Action</th>
    </tr>

<%
    List<Student> students = (List<Student>) request.getAttribute("studentList");

    if (students != null) {
        for (Student s : students) {
%>
    <tr>
        <td><%= s.getSId() %></td>
        <td><%= s.getName() %></td>
        <td><%= s.getEmail() %></td>
        <td><%= s.getDeptName() %></td>
		<td><%= s.getDivisionName() %></td>
		<td>
    	<a href="<%= request.getContextPath() %>/deleteStudent?id=<%= s.getSId() %>">
    Delete
</a>
		</td>
    </tr>
<%
        }
    }
%>

</table>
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
