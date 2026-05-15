<jsp:include page="includes/header.jsp" />

<div class="card">
<%@ page import="java.sql.ResultSet" %>

<h2>Select Lecture to Edit</h2>

<table border="1">
<tr>
    <th>Date</th>
    <th>Lecture No</th>
    <th>Action</th>
</tr>

<%
ResultSet rs = (ResultSet) request.getAttribute("lectureList");
int courseId = (int) request.getAttribute("courseId");

while (rs != null && rs.next()) {
%>
<tr>
    <td><%= rs.getDate("attendance_date") %></td>
    <td><%= rs.getInt("lecture_no") %></td>
    <td>
        <a href="loadAttendance?c_id=<%= courseId %>&date=<%= rs.getDate("attendance_date") %>&lectureNo=<%= rs.getInt("lecture_no") %>">
           Edit
        </a>
    </td>
</tr>
<% } %>

</table>

<a href="facultyCourses">Back</a>
</div>

<jsp:include page="includes/footer.jsp" />
