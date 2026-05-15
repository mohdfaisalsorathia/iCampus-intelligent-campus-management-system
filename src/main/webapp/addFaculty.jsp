<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="includes/header.jsp" />

<div class="card">
<h2>Add Faculty</h2>

<form action="addFaculty" method="post">
    Name:
    <input type="text" name="name" required><br><br>

    Email:
    <input type="email" name="email" required><br><br>

    Department:
    <select name="deptId">
        <option value="1">IT</option>
    </select><br><br>

    <button type="submit">Add Faculty</button>
</form>
</div>

<%
    String msg = request.getParameter("msg");
    String msgType = request.getParameter("msgType");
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
