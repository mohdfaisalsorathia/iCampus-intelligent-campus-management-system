<jsp:include page="includes/header.jsp" />

<div class="card">
<%@ page import="java.sql.ResultSet" %>

<h2>My Assigned Courses</h2>

<table border="1">
<tr>
    <th>Course</th>
    <th>Division</th>
    <th>Action</th>
</tr>

<%
ResultSet rs = (ResultSet) request.getAttribute("assignedCourses");

while (rs != null && rs.next()) {
%>
<tr>
    <td><%= rs.getString("course_name") %></td>
    <td><%= rs.getString("division_name") %></td>
    <td>
        <a href="markAttendance?c_id=<%= rs.getInt("c_id") %>&division_id=<%= rs.getInt("division_id") %>">
            Mark Attendance
        </a>
        <a href="editAttendance?c_id=<%= rs.getInt("c_id") %>">
    Edit Attendance
</a>
    </td>
</tr>
<% } %>

</table>

<a href="facultyDashboard.jsp">Back</a>
</div>

<jsp:include page="includes/footer.jsp" />
