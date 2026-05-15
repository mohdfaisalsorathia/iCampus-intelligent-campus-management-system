<jsp:include page="includes/header.jsp" />

<div class="card">
<%@ page import="java.sql.ResultSet" %>

<h2>Assign Course to Faculty</h2>

<form action="assignCourse" method="post">

Faculty:
<select name="facultyId">
<%
ResultSet facultyList = (ResultSet) request.getAttribute("facultyList");
while (facultyList != null && facultyList.next()) {
%>
<option value="<%= facultyList.getInt("f_id") %>">
    <%= facultyList.getString("name") %>
</option>
<% } %>
</select>
<br><br>

Course:
<select name="courseId">
<%
ResultSet courseList = (ResultSet) request.getAttribute("courseList");
while (courseList != null && courseList.next()) {
%>
<option value="<%= courseList.getInt("c_id") %>">
    <%= courseList.getString("name") %>
</option>
<% } %>
</select>
<br><br>

Division:
<select name="divisionId">
<%
ResultSet divisionList = (ResultSet) request.getAttribute("divisionList");
while (divisionList != null && divisionList.next()) {
%>
<option value="<%= divisionList.getInt("division_id") %>">
    <%= divisionList.getString("division_name") %>
</option>
<% } %>
</select>
<br><br>

<button type="submit">Assign</button>

</form>

<a href="adminDashboard.jsp">Back</a>
</div>

<jsp:include page="includes/footer.jsp" />
