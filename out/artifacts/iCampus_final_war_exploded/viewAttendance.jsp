<jsp:include page="includes/header.jsp" />

<div class="card">
<%@ page import="java.sql.ResultSet" %>

<h2>My Attendance</h2>

<table border="1">
<tr>
    <th>Course</th>
    <th>Total Lectures</th>
    <th>Present</th>
    <th>Percentage</th>
</tr>

<%
ResultSet rs = (ResultSet) request.getAttribute("attendanceData");

while (rs != null && rs.next()) {
%>
<tr>
    <td><%= rs.getString("course_name") %></td>
    <td><%= rs.getInt("total_lectures") %></td>
    <td><%= rs.getInt("present_count") %></td>
    <td><%= rs.getDouble("percentage") %> %</td>
</tr>
<% } %>

</table>

<br>
<a href="studentDashboard.jsp">Back</a>
</div>

<jsp:include page="includes/footer.jsp" />
