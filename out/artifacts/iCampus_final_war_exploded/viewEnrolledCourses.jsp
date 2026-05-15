<jsp:include page="includes/header.jsp" />

<div class="card">
<%@ page import="java.sql.ResultSet" %>

<h2>My Enrolled Courses</h2>

<table border="1">
<tr>
    <th>Course</th>
    <th>Division</th>
    <th>Faculty</th>
</tr>

<%
ResultSet rs = (ResultSet) request.getAttribute("enrolledCourses");

while (rs != null && rs.next()) {
%>
<tr>
    <td><%= rs.getString("course_name") %></td>
    <td><%= rs.getString("division_name") %></td>
    <td><%= rs.getString("faculty_name") %></td>
</tr>
<% } %>

</table>

<br>
<a href="studentDashboard.jsp">Back</a>
</div>

<jsp:include page="includes/footer.jsp" />
