<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="includes/header.jsp" />

<div class="card">
<h2>Add Student</h2>

<form action="addStudent" method="post">

    Name: <input type="text" name="name" required><br><br>

    Email: <input type="email" name="email" required><br><br>

    Department:
    <select name="deptId">
    <option value="1">IT</option>
</select>
    <br><br>

    Division:
    <select name="divisionId">
        <option value="1">SY_IT_A</option>
        <option value="2">SY_IT_B</option>
    </select>
    <br><br>

    <input type="submit" value="Add Student">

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
